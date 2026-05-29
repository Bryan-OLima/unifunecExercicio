package com.unifunec.vendas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unifunec.vendas.models.Tipo;
import com.unifunec.vendas.service.TipoService;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/tipos")
public class TipoController {

    private final TipoService tipoService;

    public TipoController(TipoService tipoService) {
        this.tipoService = tipoService;
    }

    @GetMapping("")
    public List<Tipo> getAllTipos() {
        return tipoService.getAllTipos();
    }

    @GetMapping("/{id}")
    public Tipo getTipoId(@PathVariable Integer id) {
        return tipoService.getTipoId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaTipoId(@PathVariable Integer id) {
        tipoService.apagaTipoId(id);
    }

    @PostMapping("")
    public Tipo postTipo(@RequestBody Tipo tipo) {
        return tipoService.salvaTipo(tipo);
    }

    @PutMapping("/{id}")
    @Transactional
    public Tipo putTipo(@RequestBody Tipo tipo, @PathVariable Integer id) {
        return tipoService.atualizaTipo(tipo, id);
    }
}
