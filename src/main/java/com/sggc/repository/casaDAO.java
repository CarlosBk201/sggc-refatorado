package com.sggc.repository;

import com.sggc.config.JPAUtil;
import com.sggc.model.casa;
import jakarta.persistence.EntityManager;

import java.util.List;

public class casaDAO {

    public void salvar(casa casa) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            em.persist(casa);

            em.getTransaction().commit();

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    public void atualizar(casa casa) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            casa casaEncontrada = em.find(casa.class, casa.getId());

            if (casaEncontrada == null) {
                throw new IllegalArgumentException("Casa não encontrada.");
            }

            casaEncontrada.setNumero(casa.getNumero());
            casaEncontrada.setBloco(casa.getBloco());
            casaEncontrada.setStatus(casa.getStatus());

            em.getTransaction().commit();

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    public List<casa> listar() {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT c FROM casa c", casa.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public void excluir(int id) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            casa casaEncontrada = em.find(casa.class, id);

            if (casaEncontrada != null) {

                em.getTransaction().begin();

                em.remove(casaEncontrada);

                em.getTransaction().commit();
            }

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }
}
