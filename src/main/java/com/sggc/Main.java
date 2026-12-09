
package com.sggc;

import com.sggc.view.loginForm;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // Executa os testes quando informado --test
        if (args.length > 0 && "--test".equalsIgnoreCase(args[0])) {

            System.out.println("==================================");
            System.out.println("       TESTES DO SISTEMA SGGC");
            System.out.println("==================================");

            try {

                // Testes das regras de negócio
                System.out.println("\n1. TESTES DE VALIDAÇÃO");
                testeConexao.executarTestes();

                // Testes de persistência no banco
                System.out.println("\n2. TESTES BIGDECIMAL");
                testeBigDecimal.executarTestes();

                System.out.println("\n==================================");
                System.out.println("TODOS OS TESTES FORAM APROVADOS!");
                System.out.println("==================================");

            } catch (RuntimeException | AssertionError e) {

                System.out.println("\n==================================");
                System.out.println("FALHA NA EXECUÇÃO DOS TESTES");
                System.out.println("==================================");

                e.printStackTrace();
                System.exit(1);
            }

            return;
        }

        // Inicializa a interface gráfica normalmente
        SwingUtilities.invokeLater(() -> {
            new loginForm().setVisible(true);
        });
    }
}
