package com.estoque.api.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/ping")
    public String status() {
        return "A API de Estoque está online, operante e pronta para requisições!";
    }
}