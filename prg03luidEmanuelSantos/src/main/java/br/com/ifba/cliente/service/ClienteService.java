package br.com.ifba.cliente.service;

import br.com.ifba.cliente.dao.ClienteIDao;
import br.com.ifba.cliente.entity.Cliente;
import br.com.ifba.cliente.exception.NegocioException;
import java.util.List;

public class ClienteService implements ClienteIService {

    private final ClienteIDao dao;

    public ClienteService(ClienteIDao dao) {
        this.dao = dao;
    }

    @Override
    public Cliente save(Cliente cliente) {
        // regras de negocio abaixo
        if (cliente.getLogin().isBlank()) {
            throw new NegocioException("Login obrigatório");
        }
        if (cliente.getSenha().length() < 8) {
            throw new NegocioException("Senha: minimo 8 caracteres");
        }
        if (dao.findByLogin(cliente.getLogin()) != null) {
            throw new NegocioException("Login já cadastrado");
        }
        return dao.save(cliente);
    }

    @Override
    public Cliente update(Cliente cliente) {
        return dao.update(cliente);
    }

    @Override
    public void delete(Cliente cliente) {
        dao.delete(cliente);
    }

    @Override
    public Cliente findById(Long id) {
        return dao.findById(id);
    }

    @Override
    public List<Cliente> findAll() {
        return dao.findAll();
    }

    @Override
    public Cliente findByLogin(String login) {
        return dao.findByLogin(login);
    }
}
