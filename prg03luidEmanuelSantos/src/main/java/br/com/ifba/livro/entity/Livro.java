/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.livro.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 *
 * @author luids
 */
@Entity
@Table(name = "livro")
public class Livro extends PersistenceEntity {
    //Somente o isbn deve ser unique = true, pois cada livro tem um isbn proprio
    @Column(name = "nome", nullable = false, unique = false)
    private String nome ;
    @Column(name = "escritor", nullable = false, unique = false)
    private String escritor;
    @Column(name = "isbn", nullable = false, unique = true)
    private String isbn;
    @Column(name = "valor", nullable = false, unique = false)
    private long valor;
    @Column(name = "quantidade", nullable = false, unique = false)
    private int quantidade;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    
    public Livro (String nome, String isbn, String escritor, Long valor){
        this.isbn = isbn;
        this.nome = nome;
        this.escritor = escritor;
        this.valor = valor;
    }
    
    public Livro (){
        
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEscritor(String escritor) {
        this.escritor = escritor;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void setValor(long valor) {
        this.valor = valor;
    }

    
    public String getNome() {
        return nome;
    }

    public String getEscritor() {
        return escritor;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public long getValor() {
        return valor;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    
    
}
