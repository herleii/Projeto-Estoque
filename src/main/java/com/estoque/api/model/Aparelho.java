package com.estoque.api.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "tipo")
@JsonSubTypes({
        @JsonSubTypes.Type(value = TV.class, name = "tv"),
        @JsonSubTypes.Type(value = Radio.class, name = "radio")
})
public abstract class Aparelho {
    private String marca;
    private String numeroSerie;
    private double peso;
    private Fabricante fabricante;

    public Aparelho() {}

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }
    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }
    public Fabricante getFabricante() { return fabricante; }
    public void setFabricante(Fabricante fabricante) { this.fabricante = fabricante; }
}