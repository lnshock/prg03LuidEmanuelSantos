package br.com.ifba.cliente.controller;

import br.com.ifba.cliente.entity.Cliente;
import br.com.ifba.cliente.service.ClienteIService;
import java.util.List;

// Recebe da tela e repassa para o Service
public class ClienteController implements ClienteIController {

    private final ClienteIService service; // Depende apenas do contrato do Service

    public ClienteController(ClienteIService service) {
        this.service = service; // Recebe dependencia pelo construtor
    }

    @Override
    public Cliente save(Cliente cliente) {
        return service.save(cliente); // Repassa ao Service
    }

    @Override
    public Cliente update(Cliente cliente) {
        return service.update(cliente); 
    }

    @Override
    public void delete(Cliente cliente) {
        service.delete(cliente); 
    }

    @Override
    public Cliente findById(Long id) {
        return service.findById(id);
    }

    @Override
    public List<Cliente> findAll() {
        return service.findAll(); 
    }

    @Override
    public Cliente findByLogin(String login) {
        return service.findByLogin(login);
    }
}
