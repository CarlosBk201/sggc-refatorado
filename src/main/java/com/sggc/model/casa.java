package com.sggc.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "casa")
public class casa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "numero", nullable = false)
    private int numero;

    @Column(name = "bloco", nullable = false, length = 10)
    private String bloco;

    @Column(name = "status", nullable = false, length = 20)
    private String status;

    @OneToMany(mappedBy = "casa")
    private List<usuario> moradores = new ArrayList<>();

    public casa() {
    }

    public casa(int numero, String bloco, String status) {
        this.numero = numero;
        this.bloco = bloco;
        this.status = status;
    }

    public void adicionarMorador(usuario morador) {
        if (morador != null && !moradores.contains(morador)) {
            moradores.add(morador);
            morador.setCasa(this);
        }
    }

    public void removerMorador(usuario morador) {
        if (morador != null && moradores.remove(morador)) {
            morador.setCasa(null);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getBloco() {
        return bloco;
    }

    public void setBloco(String bloco) {
        this.bloco = bloco;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<usuario> getMoradores() {
        return moradores;
    }

    @Override
    public String toString() {
        return "Casa " + numero + " - Bloco " + bloco;
    }
}