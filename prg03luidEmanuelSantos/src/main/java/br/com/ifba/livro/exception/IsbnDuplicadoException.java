package br.com.ifba.livro.exception;

public class IsbnDuplicadoException extends RuntimeException {

    public IsbnDuplicadoException(String message) {
        super(message);
    }

    public IsbnDuplicadoException(String message, Throwable cause) {
        super(message, cause);
    }
}