package com.estoque.api.controller;

import com.estoque.api.model.Aparelho;
import com.estoque.api.model.Deposito;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/relatorios")
public class RelatorioController {

    private final Deposito deposito;

    public RelatorioController(Deposito deposito) {
        this.deposito = deposito;
    }

    @GetMapping("/listar")
    public List<Aparelho> listar() {
        return deposito.getAparelhos();
    }

    @GetMapping("/contar")
    public String contar() {
        return "Total no estoque: " + deposito.getAparelhos().size();
    }
}