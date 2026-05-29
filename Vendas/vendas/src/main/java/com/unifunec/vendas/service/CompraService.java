package com.unifunec.vendas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.models.Compra;
import com.unifunec.vendas.repository.CompraRepository;

@Service
public class CompraService {

    @Autowired
    private CompraRepository compraRepository;

    public CompraService(CompraRepository compraRepository) {
        this.compraRepository = compraRepository;
    }

    public List<Compra> getAllCompras() {
        return compraRepository.findAll();
    }

    public Compra getCompraId(Long id) {
        return compraRepository.findById(id).orElse(null);
    }

    public void apagaCompraId(Long id) {
        compraRepository.deleteById(id);
    }

    public Compra salvaCompra(Compra compra) {
        return compraRepository.save(compra);
    }

    public Compra atualizaCompra(Compra compra, Long id) {
        compra.setCodcompra(id);
        return compraRepository.save(compra);
    }
}
