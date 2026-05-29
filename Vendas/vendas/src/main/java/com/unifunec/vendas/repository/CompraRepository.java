package com.unifunec.vendas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.unifunec.vendas.models.Compra;

public interface CompraRepository extends JpaRepository<Compra, Long> {
}
