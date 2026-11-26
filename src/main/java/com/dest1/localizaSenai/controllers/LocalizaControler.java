package com.dest1.localizaSenai.controllers;

import com.dest1.localizaSenai.entities.Localiza;
import com.dest1.localizaSenai.repositories.LocalizaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/localiza")
public class LocalizaControler {

    private final LocalizaRepository repository;

    public LocalizaControler(LocalizaRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public void criar(@RequestBody Localiza l) {
        repository.save(l);
    }

    @GetMapping
    public List<Localiza> mostrar() {
        return repository.findAll();
    }
}