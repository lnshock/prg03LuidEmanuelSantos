package br.com.ifba.livro.dao;

import br.com.ifba.livro.entity.Livro;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// Duble de DAO em memoria para testar o LivroService sem depender de banco de dados
public class FakeLivroDao implements LivroIDao {

    // Lista em memoria que simula a tabela de livros no banco
    private final List<Livro> livros = new ArrayList<>();

    // Simula a geracao automatica de IDs feita pelo banco
    private long proximoId = 1L;

    @Override
    public Livro save(Livro livro) {
        // Atribui um ID caso o objeto ainda nao tenha sido persistido
        if (livro.getId() == null) {
            livro.setId(proximoId++);
        }
        livros.add(livro);
        return livro;
    }

    @Override
    public Livro update(Livro livro) {
        // Localiza o livro pelo ID e substitui o registro na lista em memoria
        for (int i = 0; i < livros.size(); i++) {
            if (Objects.equals(livros.get(i).getId(), livro.getId())) {
                livros.set(i, livro);
                return livro;
            }
        }
        // Caso nao exista ainda, adiciona na lista
        livros.add(livro);
        return livro;
    }

    @Override
    public void delete(Livro livro) {
        if (livro == null) {
            return;
        }
        // Remove comparando por ID ou pela mesma referencia de objeto
        livros.removeIf(item ->
                (livro.getId() != null && Objects.equals(item.getId(), livro.getId()))
                || item == livro
        );
    }

    @Override
    public Livro findById(Long id) {
        // Busca o livro correspondente ao ID informado
        for (Livro livro : livros) {
            if (Objects.equals(livro.getId(), id)) {
                return livro;
            }
        }
        return null;
    }

    @Override
    public List<Livro> findAll() {
        // Retorna uma copia da lista para evitar modificacao externa direta
        return new ArrayList<>(livros);
    }

    @Override
    public Livro findByIsbn(String isbn) {
        if (isbn == null) {
            return null;
        }
        // Busca o livro pelo ISBN para validar unicidade ou consulta
        for (Livro livro : livros) {
            if (isbn.equals(livro.getIsbn())) {
                return livro;
            }
        }
        return null;
    }
}