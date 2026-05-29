package com.unifunec.vendas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.models.Cliente;
import com.unifunec.vendas.repository.ClienteRepository;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> getAllClientes() {
        return clienteRepository.findAll();
    }

    public Cliente getClienteId(Integer id) {
        return clienteRepository.findById(id).orElse(null);
    }

    public void apagaClienteId(Integer id) {
        clienteRepository.deleteById(id);
    }

    public Cliente salvaCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente atualizaCliente(Cliente cliente, Integer id) {
        cliente.setCodcliente(id);
        return clienteRepository.save(cliente);
    }
}
