package com.estoque.model;

import java.util.ArrayList;
import java.util.List;

// Atende ao requisito de "Agregação" da tabela
public class Deposito {
    private String nome;
    private List<Aparelho> aparelhos;

    public Deposito(String nome) {
        this.nome = nome;
        this.aparelhos = new ArrayList<>();
    }

    public void adicionarAparelho(Aparelho a) {
        this.aparelhos.add(a);
    }

    public List<Aparelho> getAparelhos() {
        return aparelhos;
    }
}