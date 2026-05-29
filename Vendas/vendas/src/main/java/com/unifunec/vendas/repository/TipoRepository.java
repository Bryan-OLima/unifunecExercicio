package com.unifunec.vendas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.unifunec.vendas.models.Tipo;

public interface TipoRepository extends JpaRepository<Tipo, Integer> {
}
