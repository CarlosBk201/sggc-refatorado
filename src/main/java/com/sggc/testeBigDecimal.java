package com.sggc;

import com.sggc.model.despesa;
import com.sggc.model.pagamento;
import com.sggc.repository.despesaDAO;
import com.sggc.repository.pagamentoDAO;

import java.math.BigDecimal;

public class testeBigDecimal {

    public static void main(String[] args) {
        executarTestes();
    }

    // Executa os testes de persistência BigDecimal
    public static void executarTestes() {

        try {

            testarDespesa();
            testarPagamento();

            System.out.println("\n==================================");
            System.out.println("TESTES BIGDECIMAL CONCLUÍDOS");
            System.out.println("Todas as verificações foram aprovadas.");
            System.out.println("==================================");

        } catch (RuntimeException | AssertionError e) {

            System.out.println("\nERRO DURANTE OS TESTES BIGDECIMAL:");
            e.printStackTrace();

            throw new RuntimeException(
                    "Os testes BigDecimal falharam.", e
            );
        }
    }

    // Testa a persistência de despesas
    private static void testarDespesa() {

        despesaDAO dao = new despesaDAO();
        int id = 0;

        try {

            System.out.println("\n========== TESTE DESPESA ==========");

            // INSERÇÃO
            despesa despesa = new despesa(
                    "TESTE_BIGDECIMAL",
                    new BigDecimal("123.45")
            );

            despesa.setDescricao("Teste temporário BigDecimal");

            dao.salvar(despesa);
            id = despesa.getId();

            verificar(id > 0, "Despesa inserida com ID válido");

            // CONSULTA
            despesa consultada = dao.buscarPorId(id);

            verificar(consultada != null, "Despesa consultada");

            verificar(
                    consultada.getValor().compareTo(new BigDecimal("123.45")) == 0,
                    "Valor inicial recuperado: 123.45"
            );

            // ATUALIZAÇÃO
            consultada.setValor(new BigDecimal("234.56"));
            consultada.setDescricao("Despesa atualizada");

            dao.atualizar(consultada);

            despesa atualizada = dao.buscarPorId(id);

            verificar(
                    atualizada != null,
                    "Despesa atualizada consultada"
            );

            verificar(
                    atualizada.getValor().compareTo(new BigDecimal("234.56")) == 0,
                    "Valor atualizado: 234.56"
            );

            System.out.println("Teste de despesa concluído!");

        } finally {

            // LIMPEZA DO REGISTRO TEMPORÁRIO
            if (id > 0) {
                dao.excluir(id);
                System.out.println("Despesa temporária removida.");
            }
        }
    }

    // Testa a persistência de pagamentos
    private static void testarPagamento() {

        pagamentoDAO dao = new pagamentoDAO();
        int id = 0;

        try {

            System.out.println("\n========== TESTE PAGAMENTO ==========");

            // INSERÇÃO
            pagamento pagamento = new pagamento(
                    new BigDecimal("150.75"),
                    "TESTE_BIGDECIMAL",
                    null
            );

            dao.salvar(pagamento);
            id = pagamento.getId();

            verificar(id > 0, "Pagamento inserido com ID válido");

            // CONSULTA
            pagamento consultado = dao.buscarPorId(id);

            verificar(consultado != null, "Pagamento consultado");

            verificar(
                    consultado.getValor().compareTo(new BigDecimal("150.75")) == 0,
                    "Valor inicial recuperado: 150.75"
            );

            // ATUALIZAÇÃO
            consultado.setValor(new BigDecimal("275.90"));
            consultado.setStatus("TESTE_ATUALIZADO");

            dao.atualizar(consultado);

            pagamento atualizado = dao.buscarPorId(id);

            verificar(
                    atualizado != null,
                    "Pagamento atualizado consultado"
            );

            verificar(
                    atualizado.getValor().compareTo(new BigDecimal("275.90")) == 0,
                    "Valor atualizado: 275.90"
            );

            verificar(
                    "TESTE_ATUALIZADO".equals(atualizado.getStatus()),
                    "Status atualizado"
            );

            System.out.println("Teste de pagamento concluído!");

        } finally {

            // LIMPEZA DO REGISTRO TEMPORÁRIO
            if (id > 0) {
                dao.excluir(id);
                System.out.println("Pagamento temporário removido.");
            }
        }
    }

    // Verifica o resultado de cada teste
    private static void verificar(boolean resultado, String descricao) {

        if (!resultado) {
            throw new AssertionError("FALHOU: " + descricao);
        }

        System.out.println("APROVADO: " + descricao);
    }
}
