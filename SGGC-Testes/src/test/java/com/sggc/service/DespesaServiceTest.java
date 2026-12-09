/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.sggc.service;

import com.sggc.model.despesa;
import com.sggc.service.despesaService;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DespesaServiceTest {

    private final despesaService service = new despesaService();

    @Test
    public void deveRejeitarDespesaNula() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.salvar(null);
        });
    }

    @Test
    public void deveRejeitarCategoriaVazia() {
        despesa despesa = new despesa("", new BigDecimal("100.00"));

        assertThrows(IllegalArgumentException.class, () -> {
            service.salvar(despesa);
        });
    }

    @Test
    public void deveRejeitarValorZero() {
        despesa despesa = new despesa("Água", BigDecimal.ZERO);

        assertThrows(IllegalArgumentException.class, () -> {
            service.salvar(despesa);
        });
    }

    @Test
    public void deveRejeitarValorNegativo() {
        despesa despesa = new despesa("Energia", new BigDecimal("-50.00"));

        assertThrows(IllegalArgumentException.class, () -> {
            service.salvar(despesa);
        });
    }

    @Test
    public void deveRejeitarDataNula() {
        despesa despesa = new despesa("Manutenção", new BigDecimal("200.00"));
        despesa.setData(null);

        assertThrows(IllegalArgumentException.class, () -> {
            service.salvar(despesa);
        });
    }
}

