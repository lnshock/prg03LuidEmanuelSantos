package br.com.ifba.livro.controller;

import br.com.ifba.livro.entity.Livro;
import java.util.List;

// Contrato da camada de controle de Livro
public interface LivroIController {

    Livro save(Livro livro);

    Livro update(Livro livro);

    void delete(Livro livro);

    Livro findById(Long id);

    List<Livro> findAll();

    Livro findByIsbn(String isbn);
}