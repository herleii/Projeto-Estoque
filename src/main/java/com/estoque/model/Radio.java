package com.estoque.model;

public class Radio extends Aparelho {
    private boolean possuiBluetooth;

    public Radio(String marca, String numeroSerie, double peso, boolean possuiBluetooth) {
        super(marca, numeroSerie, peso);
        this.possuiBluetooth = possuiBluetooth;
    }
}