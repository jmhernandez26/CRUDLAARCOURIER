
package com.laarcourier;


import com.laarcourier.entities.Paquete;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;
import java.util.Map;

public class PaqueteDAO {

    // Debe coincidir con el nombre de persistence.xml
    
    private static final EntityManagerFactory emf =
            crearEntityManagerFactory();

    private static EntityManagerFactory crearEntityManagerFactory() {
        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new IllegalStateException(
                "Falta configurar la variable DB_PASSWORD"
            );
        }

        return Persistence.createEntityManagerFactory(
            "LAARCOURIER_PU",
            Map.of("jakarta.persistence.jdbc.password", password)
        );
    }



    // =====================================================
    // GUARDAR - CREATE
    // =====================================================
    public void guardar(Paquete paquete) {

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();

            em.persist(paquete);

            em.getTransaction().commit();

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {

            em.close();
        }
    }


    // =====================================================
    // LISTAR TODOS - READ
    // =====================================================
    public List<Paquete> listarTodos() {

        EntityManager em = emf.createEntityManager();

        try {

            return em.createQuery(
                    "SELECT p FROM Paquete p ORDER BY p.id",
                    Paquete.class
            ).getResultList();

        } finally {

            em.close();
        }
    }


    // =====================================================
    // BUSCAR POR ID
    // =====================================================
    public Paquete buscarPorId(Long id) {

        EntityManager em = emf.createEntityManager();

        try {

            return em.find(Paquete.class, id);

        } finally {

            em.close();
        }
    }


    // =====================================================
    // BUSCAR
    // Busca por:
    // número de guía
    // remitente
    // destinatario
    // dirección
    // estado
    // =====================================================
    public List<Paquete> buscar(String texto) {

        EntityManager em = emf.createEntityManager();

        try {

            String busqueda = "%" + texto.toLowerCase() + "%";

            return em.createQuery(
                    "SELECT p FROM Paquete p "
                    + "WHERE LOWER(p.numeroGuia) LIKE :texto "
                    + "OR LOWER(p.remitente) LIKE :texto "
                    + "OR LOWER(p.destinatario) LIKE :texto "
                    + "OR LOWER(p.direccion) LIKE :texto "
                    + "OR LOWER(p.estado) LIKE :texto "
                    + "ORDER BY p.id",
                    Paquete.class
            )
            .setParameter("texto", busqueda)
            .getResultList();

        } finally {

            em.close();
        }
    }


    // =====================================================
    // ACTUALIZAR - UPDATE
    // =====================================================
    public void actualizar(Paquete paquete) {

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();

            em.merge(paquete);

            em.getTransaction().commit();

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {

            em.close();
        }
    }


    // =====================================================
    // ELIMINAR - DELETE
    // =====================================================
    public void eliminar(Long id) {

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();

            Paquete paquete =
                    em.find(Paquete.class, id);

            if (paquete != null) {

                em.remove(paquete);
            }

            em.getTransaction().commit();

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {

            em.close();
        }
    }


    // =====================================================
    // CERRAR ENTITY MANAGER FACTORY
    // =====================================================
    public static void cerrar() {

        if (emf != null && emf.isOpen()) {

            emf.close();
        }
    }
}