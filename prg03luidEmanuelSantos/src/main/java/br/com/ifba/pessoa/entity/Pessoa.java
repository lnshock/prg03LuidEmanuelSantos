/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.pessoa.entity;
import br.com.ifba.cliente.interfaces.Autenticavel;
import br.com.ifba.compra.entity.Compra;
import br.com.ifba.infrastructure.entity.PersistenceEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;


/**
 *
 * @author luids
 */
public abstract class Pessoa extends PersistenceEntity {
    private String nome;
    private String cpf;
    private GeneroPessoa genero;
    private String dataNascimento;
    private String telefone;
    private String email;
    private String login;
    private String senha;
    protected List <Compra> transacoesFeitas = new ArrayList<>();
    
    
    public String autenticar(String login, String senha) {
        
        return "Bem vindo" + login;
    }
   
    public  String numeroDeTransacoes(){
        return ("Numero de transacoes feitas: "+ transacoesFeitas.size() );
    }
  
    //Metodos acessores getters e setters
    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }   

    public GeneroPessoa getGenero() {
        return genero;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setGenero(GeneroPessoa genero) {
        this.genero = genero;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
    public List<Compra> getTransacoesFeitas() {
    return transacoesFeitas;
}

public void setTransacoesFeitas(List<Compra> transacoesFeitas) {
    this.transacoesFeitas = transacoesFeitas;
}
   
    @Override
    public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    Pessoa pessoa = (Pessoa) o;

    return cpf != null ? cpf.equals(pessoa.cpf) : pessoa.cpf == null;
    }

    @Override
    public int hashCode() {
    return cpf != null ? cpf.hashCode() : 0;
    }        
}
