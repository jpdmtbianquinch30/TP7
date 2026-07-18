package com.exam.jee.dao;

import com.exam.jee.entities.Produits;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;

import java.util.List;

@ApplicationScoped
public class ProduitsDao {

    private EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("tp7PU");

    public void save(Produits produits) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (produits.getId() == null) {
                em.persist(produits);
            } else {
                em.merge(produits);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Produits> findAll() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("FROM Produits", Produits.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Produits findById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Produits.class, id);
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Produits p = em.find(Produits.class, id);
            if (p != null) em.remove(p);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}