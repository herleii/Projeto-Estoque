package com.estoque.api.model;

import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class Deposito {

    private String nome = "Estoque Central API";
    private List<Aparelho> aparelhos = new ArrayList<>();

    // Construtor vazio padrão
    public Deposito() {
    }

    // Método para adicionar um aparelho na lista
    public void adicionarAparelho(Aparelho a) {
        aparelhos.add(a);
    }

    // Método para retornar a lista completa
    public List<Aparelho> getAparelhos() {
        return aparelhos;
    }

    // Getters e Setters para o nome do depósito (opcional, mas boa prática)
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}