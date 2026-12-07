package br.com.ifba.cliente;

import br.com.ifba.cliente.controller.ClienteController;
import br.com.ifba.cliente.controller.ClienteIController;
import br.com.ifba.cliente.dao.ClienteDao;
import br.com.ifba.cliente.dao.ClienteIDao;
import br.com.ifba.cliente.service.ClienteIService;
import br.com.ifba.cliente.service.ClienteService;

public class InicializadorCliente {

    public static ClienteIController criarController() {
        ClienteIDao clienteDao = new ClienteDao();
        ClienteIService clienteService = new ClienteService(clienteDao);
        return new ClienteController(clienteService);
    }
}