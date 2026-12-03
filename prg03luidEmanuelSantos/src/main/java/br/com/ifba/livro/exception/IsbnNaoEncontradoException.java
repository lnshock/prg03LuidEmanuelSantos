/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.livro.exception;

/**
 *
 * @author luids
 */
// Exceção lançada quando nenhum livro é encontrado para o ISBN informado
public class IsbnNaoEncontradoException extends RuntimeException {

    public IsbnNaoEncontradoException(String message) {
        super(message);
    }

    public IsbnNaoEncontradoException(String message, Throwable cause) {
        super(message, cause);
    }

}