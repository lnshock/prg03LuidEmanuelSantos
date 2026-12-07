package br.com.ifba.cliente.service;

import br.com.ifba.cliente.entity.Cliente;
import java.util.List;

// Contrato da camada de servico de Cliente
public interface ClienteIService {

    Cliente save(Cliente cliente);

    Cliente update(Cliente cliente);

    void delete(Cliente cliente);

    Cliente findById(Long id);

    List<Cliente> findAll();

    Cliente findByLogin(String login);
}