package com.unifunec.vendas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.models.Produto;
import com.unifunec.vendas.repository.ProdutoRepository;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> getAllProdutos() {
        return produtoRepository.findAll();
    }

    public Produto getProdutoId(Long id) {
        return produtoRepository.findById(id).orElse(null);
    }

    public void apagaProdutoId(Long id) {
        produtoRepository.deleteById(id);
    }

    public Produto salvaProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Produto atualizaProduto(Produto produto, Long id) {
        produto.setCodproduto(id);
        return produtoRepository.save(produto);
    }
}
