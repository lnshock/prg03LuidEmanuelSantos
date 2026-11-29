/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.livro.exception;

/**
 *
 * @author luids
 */
// Exceção de domínio lançada quando um livro não é encontrado pelo critério informado
public class LivroNaoEncontradoException extends RuntimeException{
  
    public LivroNaoEncontradoException(String identificador) {
        super("Livro não encontrado: " + identificador);
    }

    public LivroNaoEncontradoException(String identificador, Throwable causa) {
        super("Livro não encontrado: " + identificador, causa);
    }
}
