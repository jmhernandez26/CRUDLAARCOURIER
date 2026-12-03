package com.laarcourier;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class PruebaUnidad3 {

    public static void main(String[] args) {
        Map<String, String> configuracionPrueba = Map.of(
                "jakarta.persistence.jdbc.driver", "org.h2.Driver",
                "jakarta.persistence.jdbc.url", "jdbc:h2:mem:laarcourier_u3",
                "jakarta.persistence.jdbc.user", "sa",
                "jakarta.persistence.jdbc.password", "",
                "hibernate.hbm2ddl.auto", "create-drop"
        );

        try (EntityManagerFactory fabrica = Persistence.createEntityManagerFactory(
                     "laarCourierPU", configuracionPrueba);
             EntityManager em = fabrica.createEntityManager()) {

            guardarDatosDePrueba(em);
            em.clear();

            consultarPaginaDeEnvios(em, 1);
            consultarPaginaDeEnvios(em, 2);
            consultarFacturas(em);
            consultarEnviosPorServicio(em);
        }
    }

    private static void guardarDatosDePrueba(EntityManager em) {
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Cliente cliente = new Cliente("Ana Pérez");
            Sucursal sucursal = new Sucursal("Quito Centro");
            em.persist(cliente);
            em.persist(sucursal);

            List<Envio> envios = new ArrayList<>();

            for (int numero = 1; numero <= 6; numero++) {
                Envio envio = new Envio(
                        "LC-U3-00" + numero, "Luis Mora", "Quito", "Registrado");
                envio.asignarCliente(cliente);
                em.persist(envio);
                envios.add(envio);
            }

            em.persist(new Factura(new BigDecimal("12.50"), envios.get(0), sucursal));
            em.persist(new Factura(new BigDecimal("24.00"), envios.get(1), sucursal));

            Servicio expres = new Servicio("Exprés");
            expres.agregarEnvio(envios.get(0));
            expres.agregarEnvio(envios.get(1));
            em.persist(expres);

            Servicio seguro = new Servicio("Seguro");
            seguro.agregarEnvio(envios.get(0));
            em.persist(seguro);

            tx.commit();
        } catch (RuntimeException error) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw error;
        }
    }

    private static void consultarPaginaDeEnvios(EntityManager em, int pagina) {
        int tamano = 5;

        List<Envio> envios = em.createQuery("""
                SELECT e FROM Envio e
                WHERE e.destino = :destino AND e.estado = :estado
                ORDER BY e.numeroGuia, e.id
                """, Envio.class)
                .setParameter("destino", "Quito")
                .setParameter("estado", "Registrado")
                .setFirstResult((pagina - 1) * tamano)
                .setMaxResults(tamano)
                .getResultList();

        System.out.println("Consulta 1 | Página " + pagina + " | Filas: " + envios.size());
        for (Envio envio : envios) {
            System.out.println("  " + envio.getNumeroGuia());
        }
    }

    private static void consultarFacturas(EntityManager em) {
        List<Object[]> facturas = em.createQuery("""
                SELECT e.numeroGuia, f.total, f.id
                FROM Factura f JOIN f.envio e
                WHERE f.total < :limite
                ORDER BY f.total, f.id
                """, Object[].class)
                .setParameter("limite", new BigDecimal("20.00"))
                .setFirstResult(0)
                .setMaxResults(5)
                .getResultList();

        System.out.println("Consulta 2 | Facturas menores a 20.00: " + facturas.size());
        for (Object[] fila : facturas) {
            System.out.println("  " + fila[0] + " | Total: " + fila[1]);
        }
    }

    private static void consultarEnviosPorServicio(EntityManager em) {
        List<Envio> envios = em.createQuery("""
                SELECT DISTINCT e FROM Servicio s JOIN s.envios e
                WHERE s.nombre = :servicio
                ORDER BY e.numeroGuia, e.id
                """, Envio.class)
                .setParameter("servicio", "Exprés")
                .setFirstResult(0)
                .setMaxResults(5)
                .getResultList();

        System.out.println("Consulta 3 | Envíos con servicio Exprés: " + envios.size());
        for (Envio envio : envios) {
            System.out.println("  " + envio.getNumeroGuia());
        }
    }
}