package br.com.ifba.cliente.controller;

import br.com.ifba.cliente.entity.Cliente;
import java.util.List;

// Contrato da camada de controle de Cliente
public interface ClienteIController {

    Cliente save(Cliente cliente);

    Cliente update(Cliente cliente);

    void delete(Cliente cliente);

    Cliente findById(Long id);

    List<Cliente> findAll();

    Cliente findByLogin(String login);
}