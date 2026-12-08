package com.sggc.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "pagamento")
public class pagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "valor", nullable = false, precision = 10, scale = 2)
    private BigDecimal valor;

    private LocalDate data;

    private String status;

    @ManyToOne
    @JoinColumn(name = "casa_id")
    private casa casa;

    public pagamento() {
        data = LocalDate.now();
    }

    public pagamento(BigDecimal valor, String status, casa casa) {
        this.valor = valor;
        this.status = status;
        this.casa = casa;
        data = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public casa getCasa() {
        return casa;
    }

    public void setCasa(casa casa) {
        this.casa = casa;
    }

    @Override
    public String toString() {
        return "Pagamento R$ " + valor + " - " + status;
    }
}
