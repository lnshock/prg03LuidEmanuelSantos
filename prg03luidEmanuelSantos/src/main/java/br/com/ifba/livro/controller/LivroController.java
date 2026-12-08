package br.com.ifba.livro.controller;

import br.com.ifba.livro.entity.Livro;
import br.com.ifba.livro.service.LivroIService;
import java.util.List;

// Recebe da tela e repassa para o Service
public class LivroController implements LivroIController {

    private final LivroIService service; // Depende apenas do contrato do Service

    public LivroController(LivroIService service) {
        this.service = service; // Recebe dependencia pelo construtor
    }

    @Override
    public Livro save(Livro livro) {
        return service.save(livro); // Repassa ao Service
    }

    @Override
    public Livro update(Livro livro) {
        return service.update(livro); // Repassa ao Service
    }

    @Override
    public void delete(Livro livro) {
        service.delete(livro); // Repassa ao Service
    }

    @Override
    public Livro findById(Long id) {
        return service.findById(id); // Repassa ao Service
    }

    @Override
    public List<Livro> findAll() {
        return service.findAll(); // Repassa ao Service
    }

    @Override
    public Livro findByIsbn(String isbn) {
        return service.findByIsbn(isbn); // Repassa ao Service
    }
}