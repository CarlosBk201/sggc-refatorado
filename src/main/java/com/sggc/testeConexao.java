package com.sggc;

import com.sggc.model.casa;
import com.sggc.model.usuario;
import com.sggc.model.despesa;
import com.sggc.model.pagamento;

import com.sggc.service.casaService;
import com.sggc.service.usuarioService;
import com.sggc.service.despesaService;
import com.sggc.service.pagamentoService;

import java.math.BigDecimal;
import java.time.LocalDate;

public class testeConexao {

    public static void main(String[] args) {
        executarTestes();
    }

    // Executa os oito testes de validação
    public static void executarTestes() {

        casaService casaService = new casaService();
        usuarioService usuarioService = new usuarioService();
        despesaService despesaService = new despesaService();
        pagamentoService pagamentoService = new pagamentoService();

        int totalTestes = 0;

        try {

            // CASA
            casa casa = new casa();
            casa.setNumero(0);
            casa.setBloco("A");
            casa.setStatus("ATIVA");

            testar("Casa com número inválido",
                    () -> casaService.salvar(casa));
            totalTestes++;

            casa.setNumero(101);
            casa.setBloco("");

            testar("Casa com bloco vazio",
                    () -> casaService.salvar(casa));
            totalTestes++;

            // USUÁRIO
            usuario usuario = new usuario();
            usuario.setNome("");
            usuario.setEmail("teste@email.com");
            usuario.setTipo("Morador");

            testar("Usuário com nome vazio",
                    () -> usuarioService.salvar(usuario));
            totalTestes++;

            usuario.setNome("Teste");
            usuario.setEmail("");

            testar("Usuário com email vazio",
                    () -> usuarioService.salvar(usuario));
            totalTestes++;

            // DESPESA
            despesa despesa = new despesa();
            despesa.setCategoria("");
            despesa.setValor(new BigDecimal("100.00"));
            despesa.setData(LocalDate.now());

            testar("Despesa com categoria vazia",
                    () -> despesaService.salvar(despesa));
            totalTestes++;

            despesa.setCategoria("Teste");
            despesa.setValor(new BigDecimal("-10.00"));

            testar("Despesa com valor negativo",
                    () -> despesaService.salvar(despesa));
            totalTestes++;

            // PAGAMENTO
            pagamento pagamento = new pagamento();
            pagamento.setValor(new BigDecimal("0.00"));
            pagamento.setData(LocalDate.now());
            pagamento.setStatus("PENDENTE");

            testar("Pagamento com valor zero",
                    () -> pagamentoService.salvar(pagamento));
            totalTestes++;

            pagamento.setValor(new BigDecimal("100.00"));
            pagamento.setStatus("");

            testar("Pagamento com status vazio",
                    () -> pagamentoService.salvar(pagamento));
            totalTestes++;

            System.out.println("\n==================================");
            System.out.println("TESTES DE VALIDAÇÃO CONCLUÍDOS");
            System.out.println("Total aprovado: " + totalTestes);
            System.out.println("==================================");

        } catch (RuntimeException | AssertionError e) {

            System.out.println("\nERRO DURANTE OS TESTES DE VALIDAÇÃO:");
            e.printStackTrace();

            throw new RuntimeException(
                    "Os testes de validação falharam.", e
            );
        }
    }

    // Verifica se a validação rejeita os dados inválidos
    private static void testar(String descricao, Runnable teste) {

        try {

            teste.run();

            throw new AssertionError(
                    "Falha: " + descricao + " foi aceito."
            );

        } catch (IllegalArgumentException e) {

            System.out.println("APROVADO: " + descricao);
        }
    }
}
