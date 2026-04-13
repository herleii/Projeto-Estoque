package com.estoque.model;

public class TV extends Aparelho {
    private int polegadas;

    public TV(String marca, String numeroSerie, double peso, int polegadas) {
        super(marca, numeroSerie, peso);
        this.polegadas = polegadas;
    }
    public int getPolegadas() { return polegadas; }
}