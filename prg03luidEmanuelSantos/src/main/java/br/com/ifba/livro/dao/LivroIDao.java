/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.livro.dao;

import br.com.ifba.infrastructure.dao.GenericIDao;
import br.com.ifba.livro.entity.Livro;

/**
 *
 * @author luids
 */
public interface LivroIDao extends GenericIDao<Livro>{
    public Livro findByIsbn (String isbn);
}
