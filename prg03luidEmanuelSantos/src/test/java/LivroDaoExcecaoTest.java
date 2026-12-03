package br.com.ifba.livro.dao;

import br.com.ifba.livro.entity.Livro;
import br.com.ifba.livro.exception.IsbnNaoEncontradoException;
import br.com.ifba.livro.exception.PersistenciaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class LivroDaoTest {

    private LivroDao livroDao;

    @BeforeEach
    void setUp() {
        livroDao = new LivroDao();
    }

    @Test
    void deveLancarIsbnNaoEncontradoExceptionQuandoIsbnNaoExistir() {
        // Arrange
        String isbnInexistente = "ISBN-INEXISTENTE-999";

        // Act & Assert
        assertThrows(IsbnNaoEncontradoException.class, () -> livroDao.findByIsbn(isbnInexistente));
    }

    @Test
    void deveLancarPersistenciaExceptionAoSalvarLivroNulo() {
        // Arrange
        Livro livroNulo = null;

        // Act & Assert
        assertThrows(PersistenciaException.class, () -> livroDao.save(livroNulo));
    }

    @Test
    void deveLancarPersistenciaExceptionAoAtualizarLivroNulo() {
        // Arrange
        Livro livroNulo = null;

        // Act & Assert
        assertThrows(PersistenciaException.class, () -> livroDao.update(livroNulo));
    }

    @Test
    void deveLancarPersistenciaExceptionAoExcluirLivroNulo() {
        // Arrange
        Livro livroNulo = null;

        // Act & Assert
        assertThrows(PersistenciaException.class, () -> livroDao.delete(livroNulo));
    }
}