package com.unifunec.vendas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.models.Fornecedor;
import com.unifunec.vendas.repository.FornecedorRepository;

@Service
public class FornecedorService {

    @Autowired
    private FornecedorRepository fornecedorRepository;

    public FornecedorService(FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }

    public List<Fornecedor> getAllFornecedores() {
        return fornecedorRepository.findAll();
    }

    public Fornecedor getFornecedorId(Integer id) {
        return fornecedorRepository.findById(id).orElse(null);
    }

    public void apagaFornecedorId(Integer id) {
        fornecedorRepository.deleteById(id);
    }

    public Fornecedor salvaFornecedor(Fornecedor fornecedor) {
        return fornecedorRepository.save(fornecedor);
    }

    public Fornecedor atualizaFornecedor(Fornecedor fornecedor, Integer id) {
        fornecedor.setCodfornecedor(id);
        return fornecedorRepository.save(fornecedor);
    }
}
