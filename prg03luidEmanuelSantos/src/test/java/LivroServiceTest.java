package br.com.ifba.livro.service;

import br.com.ifba.livro.dao.FakeLivroDao;
import br.com.ifba.livro.entity.Livro;
import br.com.ifba.livro.exception.IsbnDuplicadoException;
import br.com.ifba.livro.exception.LivroInvalidoException;
import br.com.ifba.livro.exception.LivroNaoEncontradoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Testes unitarios do LivroService usando FakeLivroDao (sem banco de dados)
class LivroServiceTest {

    private FakeLivroDao fakeDao;
    private LivroIService service;

    @BeforeEach
    void setUp() {
        // Cria um duble limpo e injeta no Service antes de cada teste
        fakeDao = new FakeLivroDao();
        service = new LivroService(fakeDao);
    }

    // Helper para montar um livro valido base em cada cenario de teste
    private Livro criarLivroValido() {
        Livro livro = new Livro("Crônicas de Guardia", "978-8550804627", "Lucca", 120L);
        livro.setQuantidade(5);
        return livro;
    }

    @Test
    void deveSalvarLivroValido() {
        Livro livro = criarLivroValido();

        Livro salvo = service.save(livro);

        // Verifica se recebeu ID e foi armazenado na lista do FakeDao
        assertNotNull(salvo);
        assertNotNull(salvo.getId());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void naoDeveSalvarLivroComNomeEmBranco() {
        Livro livro = criarLivroValido();
        livro.setNome("   ");

        // Garante que a regra bloqueia nome em branco e nao salva nada
        assertThrows(LivroInvalidoException.class, () -> service.save(livro));
        assertEquals(0, service.findAll().size());
    }

    @Test
    void naoDeveSalvarLivroComAutorEmBranco() {
        Livro livro = criarLivroValido();
        livro.setEscritor("");

        // Garante que a regra bloqueia autor/escritor vazio
        assertThrows(LivroInvalidoException.class, () -> service.save(livro));
        assertEquals(0, service.findAll().size());
    }

    @Test
    void naoDeveSalvarLivroComIsbnDuplicado() {
        // Salva o primeiro livro com o ISBN informado
        Livro primeiro = criarLivroValido();
        service.save(primeiro);

        // Tenta cadastrar outro livro com o mesmo ISBN
        Livro duplicado = new Livro("A Espada Masamune", "978-8550804627", "Frog", 80L);
        duplicado.setQuantidade(2);

        // Deve barrar duplicidade de ISBN e manter apenas 1 livro
        assertThrows(IsbnDuplicadoException.class, () -> service.save(duplicado));
        assertEquals(1, service.findAll().size());
    }

    @Test
    void naoDeveSalvarLivroComValorNegativo() {
        Livro livro = criarLivroValido();
        livro.setEscritor("Magus");
        livro.setValor(-10L);

        // Valor negativo viola regra de dominio
        assertThrows(LivroInvalidoException.class, () -> service.save(livro));
    }

    @Test
    void naoDeveSalvarLivroComQuantidadeNegativa() {
        Livro livro = criarLivroValido();
        livro.setEscritor("Robo");
        livro.setQuantidade(-1);

        // Quantidade negativa viola regra de dominio
        assertThrows(LivroInvalidoException.class, () -> service.save(livro));
    }

    @Test
    void deveLancarExcecaoAoBuscarIdInexistente() {
        // Busca de ID que nao existe deve lancar LivroNaoEncontradoException
        assertThrows(LivroNaoEncontradoException.class, () -> service.findById(999L));
    }
}