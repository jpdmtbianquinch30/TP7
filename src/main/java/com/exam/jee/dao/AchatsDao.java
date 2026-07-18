package com.exam.jee.dao;

import com.exam.jee.entities.Achats;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;

import java.util.List;

@ApplicationScoped
public class AchatsDao {

    private EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("tp7PU");

    public void save(Achats achats) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (achats.getId() == null) {
                em.persist(achats);
            } else {
                em.merge(achats);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Achats> findAll() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("FROM Achats", Achats.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Achats findById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Achats.class, id);
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Achats a = em.find(Achats.class, id);
            if (a != null) em.remove(a);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}