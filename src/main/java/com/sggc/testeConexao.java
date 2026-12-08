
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

        casaService casaService = new casaService();
        usuarioService usuarioService = new usuarioService();
        despesaService despesaService = new despesaService();
        pagamentoService pagamentoService = new pagamentoService();

        try {

            // CASA
            casa casa = new casa();
            casa.setNumero(0);
            casa.setBloco("A");
            casa.setStatus("ATIVA");

            testar("Casa com número inválido",
                    () -> casaService.salvar(casa));

            casa.setNumero(101);
            casa.setBloco("");

            testar("Casa com bloco vazio",
                    () -> casaService.salvar(casa));

            // USUÁRIO
            usuario usuario = new usuario();
            usuario.setNome("");
            usuario.setEmail("teste@email.com");
            usuario.setTipo("Morador");

            testar("Usuário com nome vazio",
                    () -> usuarioService.salvar(usuario));

            usuario.setNome("Teste");
            usuario.setEmail("");

            testar("Usuário com email vazio",
                    () -> usuarioService.salvar(usuario));

            // DESPESA
            despesa despesa = new despesa();
            despesa.setCategoria("");
            despesa.setValor(new BigDecimal("100.00"));
            despesa.setData(LocalDate.now());

            testar("Despesa com categoria vazia",
                    () -> despesaService.salvar(despesa));

            despesa.setCategoria("Teste");
            despesa.setValor(new BigDecimal("-10.00"));

            testar("Despesa com valor negativo",
                    () -> despesaService.salvar(despesa));

            // PAGAMENTO
            pagamento pagamento = new pagamento();
            pagamento.setValor(new BigDecimal("0.00"));
            pagamento.setData(LocalDate.now());
            pagamento.setStatus("PENDENTE");

            testar("Pagamento com valor zero",
                    () -> pagamentoService.salvar(pagamento));

            pagamento.setValor(new BigDecimal("100.00"));
            pagamento.setStatus("");

            testar("Pagamento com status vazio",
                    () -> pagamentoService.salvar(pagamento));

            System.out.println("\nTodos os testes de validação foram concluídos!");

        } catch (RuntimeException e) {

            System.out.println("\nErro durante os testes:");
            e.printStackTrace();
        }
    }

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
