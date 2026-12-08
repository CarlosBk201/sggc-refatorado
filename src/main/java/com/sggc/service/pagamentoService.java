package com.sggc.service;

import com.sggc.model.pagamento;
import com.sggc.repository.pagamentoDAO;
import java.math.BigDecimal;
import java.util.List;

public class pagamentoService {

    private final pagamentoDAO dao = new pagamentoDAO();

    public void salvar(pagamento pagamento) {
        validar(pagamento);
        dao.salvar(pagamento);
    }

    public void atualizar(pagamento pagamento) {
        if (pagamento == null || pagamento.getId() <= 0) {
            throw new IllegalArgumentException("Pagamento inválido.");
        }

        validar(pagamento);
        dao.atualizar(pagamento);
    }

    public List<pagamento> listar() {
        return dao.listar();
    }

    public pagamento buscarPorId(int id) {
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

    private void validar(pagamento pagamento) {
        if (pagamento == null) {
            throw new IllegalArgumentException("Pagamento não pode ser nulo.");
        }

        if (pagamento.getValor() == null ||
                pagamento.getValor().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero.");
        }

        if (pagamento.getData() == null) {
            throw new IllegalArgumentException("Informe a data do pagamento.");
        }

        if (pagamento.getStatus() == null || pagamento.getStatus().isBlank()) {
            throw new IllegalArgumentException("Informe o status do pagamento.");
        }
    }
}
