package br.com.ifba.livro.service;

import br.com.ifba.livro.dao.LivroIDao;
import br.com.ifba.livro.entity.Livro;
import br.com.ifba.livro.exception.IsbnDuplicadoException;
import br.com.ifba.livro.exception.LivroInvalidoException;
import br.com.ifba.livro.exception.LivroNaoEncontradoException;
import java.util.List;

// Camada de service: concentra as regras de negocio e tem motivo proprio para mudar quando elas mudam
public class LivroService implements LivroIService {

    // Depende da abstracao LivroIDao e recebe a implementacao pelo construtor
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
        // Exclui o proprio registro para nao acusar duplicidade ao manter o mesmo ISBN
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

    @Override
    public Livro findByIsbn(String isbn) {
        if (isbn == null || isbn.isBlank()) {
            throw new LivroInvalidoException("ISBN do livro é obrigatório.");
        }
        Livro encontrado = dao.findByIsbn(isbn.trim());
        if (encontrado == null) {
            throw new LivroNaoEncontradoException("Livro não encontrado para o ISBN informado.");
        }
        return encontrado;
    }

    // Regra de negocio centralizada no Service para nao vazar para a tela nem para o DAO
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

    // Regra de negocio de unicidade do ISBN separada do acesso a dados do DAO
    private void validarIsbnUnico(String isbn, Long idLivroAtual) {
        Livro existente = dao.findByIsbn(isbn);
        if (existente != null && (idLivroAtual == null || !existente.getId().equals(idLivroAtual))) {
            throw new IsbnDuplicadoException("Já existe um livro cadastrado com este ISBN.");
        }
    }
}   