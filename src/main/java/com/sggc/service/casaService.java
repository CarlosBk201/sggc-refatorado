
package com.sggc.service;

import com.sggc.model.casa;
import com.sggc.repository.casaDAO;

import java.util.List;

public class casaService {

    private final casaDAO casaDAO;

    public casaService() {
        this.casaDAO = new casaDAO();
    }

    public void salvar(casa casa) {

        validarDados(casa);

        casaDAO.salvar(casa);
    }

    public void atualizar(casa casa) {

        validarDados(casa);

        if (casa.getId() <= 0) {
            throw new IllegalArgumentException(
                    "O ID da casa é inválido."
            );
        }

        casaDAO.atualizar(casa);
    }

    public List<casa> listar() {
        return casaDAO.listar();
    }

    public void excluir(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID da casa é inválido."
            );
        }

        casaDAO.excluir(id);
    }

    private void validarDados(casa casa) {

        if (casa == null) {
            throw new IllegalArgumentException(
                    "A casa não pode ser nula."
            );
        }

        if (casa.getNumero() <= 0) {
            throw new IllegalArgumentException(
                    "O número da casa deve ser válido."
            );
        }

        if (casa.getBloco() == null || casa.getBloco().isBlank()) {
            throw new IllegalArgumentException(
                    "O bloco deve ser informado."
            );
        }

        if (casa.getStatus() == null || casa.getStatus().isBlank()) {
            throw new IllegalArgumentException(
                    "O status deve ser informado."
            );
        }
    }
}