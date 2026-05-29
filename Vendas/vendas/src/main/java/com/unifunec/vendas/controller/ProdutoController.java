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

import com.unifunec.vendas.models.Produto;
import com.unifunec.vendas.service.ProdutoService;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping("")
    public List<Produto> getAllProdutos() {
        return produtoService.getAllProdutos();
    }

    @GetMapping("/{id}")
    public Produto getProdutoId(@PathVariable Long id) {
        return produtoService.getProdutoId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaProdutoId(@PathVariable Long id) {
        produtoService.apagaProdutoId(id);
    }

    @PostMapping("")
    public Produto postProduto(@RequestBody Produto produto) {
        return produtoService.salvaProduto(produto);
    }

    @PutMapping("/{id}")
    @Transactional
    public Produto putProduto(@RequestBody Produto produto, @PathVariable Long id) {
        return produtoService.atualizaProduto(produto, id);
    }
}
