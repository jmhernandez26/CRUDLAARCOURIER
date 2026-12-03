package com.laarcourier;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class LaarCourier {

    public static void main(String[] args) {
        System.out.println("=== LAARCOURIER | Gestión de envíos ===");

        try (EntityManagerFactory fabrica =
                     Persistence.createEntityManagerFactory("laarCourierPU");
             EntityManager em = fabrica.createEntityManager()) {

            EntityTransaction transaccion = em.getTransaction();

            try {
                // 1. Crear un envío de prueba.
                transaccion.begin();
                Envio envio = new Envio("LC-001", "Ana Pérez", "Quito", "Registrado");
                em.persist(envio);
                transaccion.commit();

                Long id = envio.getId();
                System.out.println("1. Envío registrado: " + envio.getNumeroGuia());

                // 2. Leer el envío desde PostgreSQL.
                em.clear();
                Envio guardado = em.find(Envio.class, id);
                if (guardado == null) {
                    throw new IllegalStateException("No se encontró el envío con ID " + id);
                }
                System.out.println("2. Envío encontrado: " + guardado.getDestinatario()
                        + " | " + guardado.getDestino()
                        + " | " + guardado.getEstado());

                // 3. Actualizar el estado.
                transaccion.begin();
                guardado.setEstado("En tránsito");
                transaccion.commit();
                System.out.println("3. Estado actualizado: " + guardado.getEstado());

                // 4. Borrar el envío de prueba de esta ejecución.
                transaccion.begin();
                em.remove(guardado);
                transaccion.commit();
                System.out.println("4. Envío de prueba eliminado: " + guardado.getNumeroGuia());

            } catch (RuntimeException error) {
                if (transaccion.isActive()) {
                    transaccion.rollback();
                }
                throw error;
            }
        }
    }
}