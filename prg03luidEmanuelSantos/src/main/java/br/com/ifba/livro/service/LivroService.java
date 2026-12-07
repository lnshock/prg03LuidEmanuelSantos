package br.com.ifba.livro.service;

import br.com.ifba.livro.dao.LivroIDao;
import br.com.ifba.livro.entity.Livro;
import br.com.ifba.livro.exception.IsbnDuplicadoException;
import br.com.ifba.livro.exception.LivroInvalidoException;
import br.com.ifba.livro.exception.LivroNaoEncontradoException;
import java.util.List;

public class LivroService implements LivroIService {

    private final LivroIDao dao;

    public LivroService(LivroIDao dao) {
        this.dao = dao;
    }

    @Override
    public Livro save(Livro livro) {
        validarLivro(livro);
        validarIsbnUnico(livro.getIsbn(), null);
        return dao.save(livro);
    }

    @Override
    public Livro update(Livro livro) {
        if (livro == null || livro.getId() == null) {
            throw new LivroInvalidoException("Livro ou ID inválido para atualização.");
        }
        validarLivro(livro);
        validarIsbnUnico(livro.getIsbn(), livro.getId());
        return dao.update(livro);
    }

    @Override
    public void delete(Livro livro) {
        if (livro == null || livro.getId() == null) {
            throw new LivroInvalidoException("Livro inválido para exclusão.");
        }
        dao.delete(livro);
    }

    @Override
    public Livro findById(Long id) {
        if (id == null || id <= 0) {
            throw new LivroInvalidoException("ID do livro inválido.");
        }
        Livro encontrado = dao.findById(id);
        if (encontrado == null) {
            throw new LivroNaoEncontradoException("Livro não encontrado para o ID informado.");
        }
        return encontrado;
    }

    @Override
    public List<Livro> findAll() {
        return dao.findAll();
    }

    private void validarLivro(Livro livro) {
        if (livro == null) {
            throw new LivroInvalidoException("Os dados do livro são obrigatórios.");
        }
        if (livro.getNome() == null || livro.getNome().isBlank()) {
            throw new LivroInvalidoException("O nome do livro é obrigatório.");
        }
        if (livro.getEscritor() == null || livro.getEscritor().isBlank()) {
            throw new LivroInvalidoException("O autor/escritor do livro é obrigatório.");
        }
        if (livro.getIsbn() == null || livro.getIsbn().isBlank()) {
            throw new LivroInvalidoException("O ISBN do livro é obrigatório.");
        }
        if (livro.getValor() < 0) {
            throw new LivroInvalidoException("O valor do livro não pode ser negativo.");
        }
        if (livro.getQuantidade() < 0) {
            throw new LivroInvalidoException("A quantidade do livro não pode ser negativa.");
        }
    }

    private void validarIsbnUnico(String isbn, Long idAtual) {
        Livro existente = dao.findByIsbn(isbn);
        if (existente != null && (idAtual == null || !existente.getId().equals(idAtual))) {
            throw new IsbnDuplicadoException("Já existe um livro cadastrado com este ISBN.");
        }
    }
}