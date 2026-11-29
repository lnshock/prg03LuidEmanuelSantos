import br.com.ifba.livro.exception.LivroNaoEncontradoException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

class LivroNaoEncontradoExceptionTest {

    private String buscarIsbnOuLancar(List<String> isbnsCadastrados, String isbnBuscado) {
        if (isbnsCadastrados == null || !isbnsCadastrados.contains(isbnBuscado)) {
            throw new LivroNaoEncontradoException("ISBN " + isbnBuscado);
        }
        return isbnBuscado;
    }

    @Test
    void deveLancarLivroNaoEncontradoExceptionQuandoIsbnNaoExistir() {
        List<String> baseSimulada = List.of("978-8535902778", "978-0132350884");

        LivroNaoEncontradoException ex = assertThrows(
                LivroNaoEncontradoException.class,
                () -> buscarIsbnOuLancar(baseSimulada, "978-0000000000")
        );

        assertNotNull(ex.getMessage());
        assertTrue(ex.getMessage().contains("978-0000000000"));
    }

    @Test
    void deveLancarLivroNaoEncontradoExceptionQuandoListaEstiverVazia() {
        List<String> baseVazia = Collections.emptyList();

        LivroNaoEncontradoException ex = assertThrows(
                LivroNaoEncontradoException.class,
                () -> buscarIsbnOuLancar(baseVazia, "1234567890")
        );

        assertEquals("Livro não encontrado: ISBN 1234567890", ex.getMessage());
    }

    @Test
    void devePreservarCausaQuandoConstrutorComThrowableForUsado() {
        Throwable causaRaiz = new IllegalStateException("Falha na consulta");

        LivroNaoEncontradoException ex = new LivroNaoEncontradoException("ID 99", causaRaiz);

        assertEquals("Livro não encontrado: ID 99", ex.getMessage());
        assertEquals(causaRaiz, ex.getCause());
    }
}