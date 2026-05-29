package com.unifunec.vendas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.models.Tipo;
import com.unifunec.vendas.repository.TipoRepository;

@Service
public class TipoService {

    @Autowired
    private TipoRepository tipoRepository;

    public TipoService(TipoRepository tipoRepository) {
        this.tipoRepository = tipoRepository;
    }

    public List<Tipo> getAllTipos() {
        return tipoRepository.findAll();
    }

    public Tipo getTipoId(Integer id) {
        return tipoRepository.findById(id).orElse(null);
    }

    public void apagaTipoId(Integer id) {
        tipoRepository.deleteById(id);
    }

    public Tipo salvaTipo(Tipo tipo) {
        return tipoRepository.save(tipo);
    }

    public Tipo atualizaTipo(Tipo tipo, Integer id) {
        tipo.setCodtipo(id);
        return tipoRepository.save(tipo);
    }
}
