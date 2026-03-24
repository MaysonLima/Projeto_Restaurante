package com.cardapio.restaurante.controller;

import org.springframework.web.bind.annotation.*;
import com.cardapio.restaurante.model.Prato; // seu model de prato
import com.cardapio.restaurante.repository.PratoRepository; // seu JPA repository
import java.util.List;

@RestController
@RequestMapping("/pratos")
@CrossOrigin(origins = "http://localhost:3000") // libera o React
public class PratoController {

    private final PratoRepository repository;

    public PratoController(PratoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Prato> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Prato addPrato(@RequestBody Prato prato) {
        return repository.save(prato);
    }
}