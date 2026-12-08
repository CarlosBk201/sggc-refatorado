package com.sggc.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.HashMap;
import java.util.Map;

public class JPAUtil {

    private static final EntityManagerFactory emf = criarFactory();

    // Cria a conexão utilizando variáveis de ambiente
    private static EntityManagerFactory criarFactory() {

        String usuario = System.getenv("SGGC_DB_USER");
        String senha = System.getenv("SGGC_DB_PASSWORD");

        if (usuario == null || senha == null) {
            throw new IllegalStateException(
                    "Configure as variáveis SGGC_DB_USER e SGGC_DB_PASSWORD."
            );
        }

        Map<String, Object> propriedades = new HashMap<>();

        propriedades.put("jakarta.persistence.jdbc.user", usuario);
        propriedades.put("jakarta.persistence.jdbc.password", senha);

        return Persistence.createEntityManagerFactory(
                "SGGCPU",
                propriedades
        );
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void fecharConexao() {
        if (emf.isOpen()) {
            emf.close();
        }
    }
}
