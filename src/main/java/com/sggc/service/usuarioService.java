
package com.sggc.service;

import com.sggc.model.usuario;
import com.sggc.repository.usuarioDAO;

import java.util.List;

public class usuarioService {

    private final usuarioDAO usuarioDAO;

    public usuarioService() {
        this.usuarioDAO = new usuarioDAO();
    }

    public void salvar(usuario usuario) {
        validarDados(usuario);
        usuarioDAO.salvar(usuario);
    }

    public void atualizar(usuario usuario) {
        validarDados(usuario);

        if (usuario.getId() <= 0) {
            throw new IllegalArgumentException("O ID do usuário é inválido.");
        }

        usuarioDAO.atualizar(usuario);
    }

    public List<usuario> listar() {
        return usuarioDAO.listar();
    }

    public usuario buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("O ID do usuário é inválido.");
        }

        return usuarioDAO.buscarPorId(id);
    }

    public void excluir(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("O ID do usuário é inválido.");
        }

        usuarioDAO.excluir(id);
    }

    private void validarDados(usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("O usuário não pode ser nulo.");
        }

        if (usuario.getNome() == null || usuario.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome deve ser informado.");
        }

        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new IllegalArgumentException("O e-mail deve ser informado.");
        }

        if (usuario.getTipo() == null || usuario.getTipo().isBlank()) {
            throw new IllegalArgumentException("O tipo de usuário deve ser informado.");
        }
    }
}
