package com.estoque.model;

import java.io.Serializable;

public abstract class Aparelho implements Serializable, Transferivel {
    private String marca;
    private String numeroSerie;
    private double peso;

    public Aparelho(String marca, String numeroSerie, double peso) {
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        this.peso = peso;
    }

    public String getMarca() { return marca; }
    public String getNumeroSerie() { return numeroSerie; }
    public double getPeso() { return peso; }
    public void setMarca(String marca) { this.marca = marca; }

    @Override
    public boolean transferir(Deposito destino) {
        destino.adicionarAparelho(this);
        return true;
    }

    @Override
    public String toString() {
        return "Marca: " + marca + " | Série: " + numeroSerie + " | Peso: " + peso + "kg";
    }
}