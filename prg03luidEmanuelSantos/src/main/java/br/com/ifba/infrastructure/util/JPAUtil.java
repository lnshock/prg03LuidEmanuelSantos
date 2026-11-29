/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.infrastructure.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
/**
 *
 * @author luids
 */
public class JPAUtil {
    
    //Criando a "fabrica" do exemplo para criar os EntityManager
    private static final EntityManagerFactory FACTORY =
            Persistence.createEntityManagerFactory("br.com.ifba.login.view_prg03luidEmanuelSantos_jar_1.0-SNAPSHOTPU");
    
    public static EntityManager getEntityManager(){
            return FACTORY.createEntityManager();
    //Retorna um EntityManager novo para cada chamado           
    }
}
