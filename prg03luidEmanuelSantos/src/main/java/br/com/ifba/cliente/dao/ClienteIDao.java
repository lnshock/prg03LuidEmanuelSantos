/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.cliente.dao;

import br.com.ifba.cliente.entity.Cliente;
import br.com.ifba.infrastructure.dao.GenericIDao;

/**
 *
 * @author luids
 */
public interface ClienteIDao extends GenericIDao<Cliente> {

    Cliente findByLogin(String login);
    Cliente findByCpf(String cpf);
}