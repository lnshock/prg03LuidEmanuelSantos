package br.com.ifba.livro.service;

import br.com.ifba.livro.entity.Livro;
import java.util.List;

// Contrato da camada de servico de Livro
public interface LivroIService {

    Livro save(Livro livro);

    Livro update(Livro livro);

    void delete(Livro livro);

    Livro findById(Long id);

    List<Livro> findAll();

    Livro findByIsbn(String isbn);
}