package com.exam.jee.dao;

import com.exam.jee.entities.Users;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;

import java.util.List;

@ApplicationScoped
public class UsersDao {

    private EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("tp7PU");

    public void save(Users users) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (users.getId() == null) {
                em.persist(users);
            } else {
                em.merge(users);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Users> findAll() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("FROM Users", Users.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Users findById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Users.class, id);
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Users u = em.find(Users.class, id);
            if (u != null) em.remove(u);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}