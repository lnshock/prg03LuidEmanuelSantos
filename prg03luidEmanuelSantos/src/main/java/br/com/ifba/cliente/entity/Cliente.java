    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
     */
    package br.com.ifba.cliente.entity;


    import br.com.ifba.cliente.interfaces.Autenticavel;
    import br.com.ifba.pessoa.entity.GeneroPessoa;
    import br.com.ifba.pessoa.entity.Pessoa;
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
    @Table(name = "cliente")
    public class Cliente extends Pessoa implements Autenticavel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
        //Construtor sem parametros
        public Cliente() {
            
        }
        //Construtor com parametros
          public Cliente(String nome, String cpf, String login, String senha) {
            setNome(nome);
            setCpf(cpf);
            setLogin(login);
            setSenha(senha);

        }
         //Modificando a classe herdada de acordo com a necessidade da classe filha
        @Override
        public String numeroDeTrasacoes(){
             return ("Numero de compras realizadas: "+ transacoesFeitas.size() );
        }
          @Override
          public String autenticar(String login, String senha) {
          return "Cliente autenticado: " + login;
        }
        @Override
        public  String processar(Autenticavel pessoa, String login, String senha){
           return "Cliente: " + login;
        }
        
 


    }
