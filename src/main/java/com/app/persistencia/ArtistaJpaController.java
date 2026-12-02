package com.app.persistencia;

import com.app.logica.Artista;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

public class ArtistaJpaController {

    private EntityManagerFactory emf = null;

    public ArtistaJpaController() {
        emf = Persistence.createEntityManagerFactory("ejemplojpa");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void crear(Artista art) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(art);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public Artista buscarUno(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Artista.class, id);
        } finally {
            em.close();
        }
    }

    public List<Artista> buscarTodos() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT a FROM Artista a", Artista.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}