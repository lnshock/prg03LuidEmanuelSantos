/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.livro.dao;

import br.com.ifba.infrastructure.dao.GenericDao;
import br.com.ifba.infrastructure.util.JPAUtil;
import br.com.ifba.livro.entity.Livro;
import br.com.ifba.livro.exception.IsbnNaoEncontradoException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

/**
 *
 * @author luids
 */
// Herda o CRUD do GenericDao e implementa o contrato específico de Livro
public class LivroDao extends GenericDao<Livro> implements LivroIDao {

    // Informa ao GenericDao qual entidade este DAO manipula
    public LivroDao() {
        super(Livro.class);
    }

    // Consulta JPQL filtrando por isbn
    @Override
    public Livro findByIsbn(String isbn) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT l FROM Livro l WHERE l.isbn = :isbn", Livro.class)
                    .setParameter("isbn", isbn)
                    .getSingleResult();
        } catch (NoResultException e) {
            // Converte ausência de resultado na exceção específica do domínio
            throw new IsbnNaoEncontradoException("Livro não encontrado para o ISBN: " + isbn, e);
        } finally {
            em.close();
        }
    }

}