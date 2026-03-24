package com.cardapio.restaurante.controller;

import com.cardapio.restaurante.model.Prato;
import com.cardapio.restaurante.repository.PratoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pratos")
@CrossOrigin("*")
public class PratoController {
    private final PratoRepository repository;

    public PratoController(PratoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Prato> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Prato criar(@RequestBody Prato prato) {
        return repository.save(prato);
    }

    @PutMapping("/{id}")
    public Prato atualizar(@PathVariable Long id, @RequestBody Prato pratoAtualizado) {
        return repository.findById(id).map(prato -> {
            prato.setNome(pratoAtualizado.getNome());
            prato.setDescricao(pratoAtualizado.getDescricao());
            prato.setPreco(pratoAtualizado.getPreco());
            prato.setCategoria(pratoAtualizado.getCategoria());
            prato.setImagemUrl(pratoAtualizado.getImagemUrl());
            return repository.save(prato);
        }).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}