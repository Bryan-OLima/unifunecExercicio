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

import com.unifunec.vendas.models.Compra;
import com.unifunec.vendas.service.CompraService;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/compras")
public class CompraController {

    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @GetMapping("")
    public List<Compra> getAllCompras() {
        return compraService.getAllCompras();
    }

    @GetMapping("/{id}")
    public Compra getCompraId(@PathVariable Long id) {
        return compraService.getCompraId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaCompraId(@PathVariable Long id) {
        compraService.apagaCompraId(id);
    }

    @PostMapping("")
    public Compra postCompra(@RequestBody Compra compra) {
        return compraService.salvaCompra(compra);
    }

    @PutMapping("/{id}")
    @Transactional
    public Compra putCompra(@RequestBody Compra compra, @PathVariable Long id) {
        return compraService.atualizaCompra(compra, id);
    }
}
