/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.cliente.dao;

import br.com.ifba.cliente.entity.Cliente;
import br.com.ifba.infrastructure.dao.GenericDao;
import br.com.ifba.infrastructure.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 *
 * @author luids
 */
public class ClienteDao extends GenericDao <Cliente>implements ClienteIDao{

  public ClienteDao() {
        super(Cliente.class);
    }

    @Override
    public Cliente findByLogin(String login) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Cliente> resultados = em.createQuery(
                    "SELECT c FROM Cliente c WHERE c.login = :login", Cliente.class)
                    .setParameter("login", login)
                    .getResultList();
            return resultados.isEmpty() ? null : resultados.get(0);
        } finally {
            em.close();
        }
    }

    @Override
    public Cliente findByCpf(String cpf) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Cliente> resultados = em.createQuery(
                    "SELECT c FROM Cliente c WHERE c.cpf = :cpf", Cliente.class)
                    .setParameter("cpf", cpf)
                    .getResultList();
            return resultados.isEmpty() ? null : resultados.get(0);
        } finally {
            em.close();
        }
    }
}    

