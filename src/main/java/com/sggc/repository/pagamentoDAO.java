package com.sggc.repository;

import com.sggc.config.JPAUtil;
import com.sggc.model.pagamento;
import jakarta.persistence.EntityManager;
import java.util.List;

public class pagamentoDAO {

    public void salvar(pagamento pagamento) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(pagamento);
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

    public void atualizar(pagamento pagamento) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            pagamento existente = em.find(pagamento.class, pagamento.getId());

            if (existente == null) {
                throw new RuntimeException("Pagamento não encontrado.");
            }

            existente.setValor(pagamento.getValor());
            existente.setData(pagamento.getData());
            existente.setStatus(pagamento.getStatus());
            existente.setCasa(pagamento.getCasa());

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

    public List<pagamento> listar() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT p FROM pagamento p", pagamento.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public pagamento buscarPorId(int id) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.find(pagamento.class, id);

        } finally {
            em.close();
        }
    }

    public void excluir(int id) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            pagamento pagamento = em.find(pagamento.class, id);

            if (pagamento != null) {
                em.remove(pagamento);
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