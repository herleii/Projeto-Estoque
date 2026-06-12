package com.estoque.api.model;

public class Radio extends Aparelho {
    private boolean possuiBluetooth;

    public Radio() {}

    public boolean isPossuiBluetooth() { return possuiBluetooth; }
    public void setPossuiBluetooth(boolean possuiBluetooth) { this.possuiBluetooth = possuiBluetooth; }
}