package com.unifunec.vendas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.unifunec.vendas.models.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
