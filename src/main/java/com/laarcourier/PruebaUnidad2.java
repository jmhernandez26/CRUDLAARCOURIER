package com.laarcourier;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class PruebaUnidad2 {

    public static void main(String[] args) {
        try (EntityManagerFactory fabrica =
                     Persistence.createEntityManagerFactory("laarCourierPU");
             EntityManager em = fabrica.createEntityManager()) {

            EntityTransaction tx = em.getTransaction();

            try {
                tx.begin();

                Cliente cliente = new Cliente("Ana Pérez");
                Envio envio = new Envio("LC-U2-001", "Luis Mora", "Quito", "Registrado");
                envio.asignarCliente(cliente);

                System.out.println("1. Envío nuevo: " + envio.getNumeroGuia());

                em.persist(cliente);
                em.persist(envio);
                System.out.println("2. Envío gestionado: " + em.contains(envio));

                Long clienteId = cliente.getId();
                Long envioId = envio.getId();

                em.detach(envio);
                System.out.println("3. Envío separado: " + !em.contains(envio));

                envio.setEstado("En tránsito");
                Envio gestionado = em.merge(envio);
                em.flush();
                System.out.println("4. Estado actualizado: " + gestionado.getEstado());

                // Vaciar el contexto para que la consulta vuelva a leer la base.
                em.clear();

                List<Envio> envios = em.createQuery("""
                        SELECT e FROM Envio e
                        JOIN FETCH e.cliente
                        WHERE e.cliente.id = :clienteId
                        ORDER BY e.id
                        """, Envio.class)
                        .setParameter("clienteId", clienteId)
                        .getResultList();

                System.out.println("5. Envíos encontrados con JPQL: " + envios.size());
                for (Envio resultado : envios) {
                    System.out.println("   " + resultado.getNumeroGuia()
                            + " | Cliente: " + resultado.getCliente().getNombre()
                            + " | Estado: " + resultado.getEstado());
                }

                // Eliminar únicamente los datos creados por esta demostración.
                em.remove(em.find(Envio.class, envioId));
                em.flush();
                em.remove(em.find(Cliente.class, clienteId));

                tx.commit();
                System.out.println("6. Datos de prueba eliminados.");

            } catch (RuntimeException error) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw error;
            }
        }
    }
}