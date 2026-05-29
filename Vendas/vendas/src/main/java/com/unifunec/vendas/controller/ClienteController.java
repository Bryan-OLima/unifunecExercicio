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

import com.unifunec.vendas.models.Cliente;
import com.unifunec.vendas.service.ClienteService;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping("")
    public List<Cliente> getAllClientes() {
        return clienteService.getAllClientes();
    }

    @GetMapping("/{id}")
    public Cliente getClienteId(@PathVariable Integer id) {
        return clienteService.getClienteId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaClienteId(@PathVariable Integer id) {
        clienteService.apagaClienteId(id);
    }

    @PostMapping("")
    public Cliente postCliente(@RequestBody Cliente cliente) {
        return clienteService.salvaCliente(cliente);
    }

    @PutMapping("/{id}")
    @Transactional
    public Cliente putCliente(@RequestBody Cliente cliente, @PathVariable Integer id) {
        return clienteService.atualizaCliente(cliente, id);
    }
}
