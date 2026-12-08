
package com.sggc.repository;

import com.sggc.config.JPAUtil;
import com.sggc.model.despesa;
import jakarta.persistence.EntityManager;
import java.util.List;

public class despesaDAO {

    public void salvar(despesa despesa) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(despesa);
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

    public void atualizar(despesa despesa) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            despesa existente = em.find(despesa.class, despesa.getId());

            if (existente == null) {
                throw new RuntimeException("Despesa não encontrada.");
            }

            existente.setCategoria(despesa.getCategoria());
            existente.setValor(despesa.getValor());
            existente.setData(despesa.getData());
            existente.setDescricao(despesa.getDescricao());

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

    public List<despesa> listar() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT d FROM despesa d", despesa.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public despesa buscarPorId(int id) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.find(despesa.class, id);

        } finally {
            em.close();
        }
    }

    public void excluir(int id) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            despesa despesa = em.find(despesa.class, id);

            if (despesa != null) {
                em.remove(despesa);
            }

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
}
