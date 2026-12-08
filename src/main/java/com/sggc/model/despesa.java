package com.sggc.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "despesa")
public class despesa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String categoria;

    @Column(name = "valor", nullable = false, precision = 10, scale = 2)
    private BigDecimal valor;

    private LocalDate data;

    @Column(name = "descricao", length = 200)
    private String descricao;

    @ManyToMany
    @JoinTable(
            name = "despesa_pagamento",
            joinColumns = @JoinColumn(name = "Despesa_ID"),
            inverseJoinColumns = @JoinColumn(name = "pagamentos_ID")
    )
    private List<pagamento> pagamentos = new ArrayList<>();

    public despesa() {
        data = LocalDate.now();
    }

    public despesa(String categoria, BigDecimal valor) {
        this.categoria = categoria;
        this.valor = valor;
        data = LocalDate.now();
    }

    public void adicionarPagamento(pagamento pagamento) {
        if (pagamento != null && !pagamentos.contains(pagamento)) {
            pagamentos.add(pagamento);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public List<pagamento> getPagamentos() {
        return pagamentos;
    }

    public void setPagamentos(List<pagamento> pagamentos) {
        this.pagamentos = pagamentos;
    }

    @Override
    public String toString() {
        return categoria + " - R$ " + valor;
    }
}
