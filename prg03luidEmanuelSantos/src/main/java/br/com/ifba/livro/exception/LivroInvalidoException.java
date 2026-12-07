package br.com.ifba.livro.exception;

public class LivroInvalidoException extends RuntimeException {

    public LivroInvalidoException(String message) {
        super(message);
    }

    public LivroInvalidoException(String message, Throwable cause) {
        super(message, cause);
    }
}