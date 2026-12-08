package com.sggc.repository;

import com.sggc.config.JPAUtil;
import com.sggc.model.usuario;
import jakarta.persistence.EntityManager;

import java.util.List;

public class usuarioDAO {

    public void salvar(usuario usuario) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            em.persist(usuario);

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

    public void atualizar(usuario usuario) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            usuario existente = em.find(usuario.class, usuario.getId());

            if (existente == null) {
                throw new IllegalArgumentException("Usuário não encontrado.");
            }

            existente.setNome(usuario.getNome());
            existente.setEmail(usuario.getEmail());
            existente.setSenha(usuario.getSenha());
            existente.setTipo(usuario.getTipo());
            existente.setCelular(usuario.getCelular());
            existente.setCasa(usuario.getCasa());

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

    public List<usuario> listar() {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT u FROM usuario u", usuario.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public usuario buscarPorId(int id) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.find(usuario.class, id);

        } finally {
            em.close();
        }
    }

    public void excluir(int id) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            usuario usuario = em.find(usuario.class, id);

            if (usuario != null) {
                em.remove(usuario);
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