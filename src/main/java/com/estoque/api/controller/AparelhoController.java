package com.estoque.api.controller;

import com.estoque.api.model.Aparelho;
import com.estoque.api.model.Deposito;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/aparelhos")
public class AparelhoController {

    private final Deposito deposito;

    public AparelhoController(Deposito deposito) {
        this.deposito = deposito;
    }

    @PostMapping
    public String adicionar(@RequestBody Aparelho aparelho) {
        deposito.adicionarAparelho(aparelho);
        return "Sucesso: Aparelho " + aparelho.getNumeroSerie() + " adicionado!";
    }

    @DeleteMapping("/{numeroSerie}")
    public String remover(@PathVariable String numeroSerie) {
        deposito.getAparelhos().removeIf(a -> a.getNumeroSerie().equals(numeroSerie));
        return "Sucesso: Aparelho removido se existia.";
    }
}