package com.unifunec.vendas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.unifunec.vendas.models.Fornecedor;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Integer> {
}
