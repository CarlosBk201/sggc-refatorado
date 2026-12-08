
package com.sggc.service;

import com.sggc.model.despesa;
import com.sggc.repository.despesaDAO;
import java.math.BigDecimal;
import java.util.List;

public class despesaService {

    private final despesaDAO dao = new despesaDAO();

    public void salvar(despesa despesa) {
        validar(despesa);
        dao.salvar(despesa);
    }

    public void atualizar(despesa despesa) {
        if (despesa == null || despesa.getId() <= 0) {
            throw new IllegalArgumentException("Despesa inválida.");
        }

        validar(despesa);
        dao.atualizar(despesa);
    }

    public List<despesa> listar() {
        return dao.listar();
    }

    public despesa buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }

        return dao.buscarPorId(id);
    }

    public void excluir(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }

        dao.excluir(id);
    }

    private void validar(despesa despesa) {
        if (despesa == null) {
            throw new IllegalArgumentException("Despesa não pode ser nula.");
        }

        if (despesa.getCategoria() == null || despesa.getCategoria().isBlank()) {
            throw new IllegalArgumentException("Informe a categoria da despesa.");
        }

        if (despesa.getValor() == null ||
                despesa.getValor().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero.");
        }

        if (despesa.getData() == null) {
            throw new IllegalArgumentException("Informe a data da despesa.");
        }
    }
}
