/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.valid;

import model.entities.Autor;
import model.exceptions.AutorExceptions;

/**
 *
 * @author izabe
 */
public class ValidacaoAutor {
    public Autor validacao(String nome, String cidadeNatal){
        Autor a = new Autor();
        
        if(nome.isEmpty()){
            throw new AutorExceptions("Error - Campo vazio: 'nome'");
        }
        a.setNome(nome);
        
        if(cidadeNatal.isEmpty()){
             throw new AutorExceptions("Error - Campo vazio: 'cidade natal'");
        }
        a.setCidadeNatal(cidadeNatal);
        
        return a;
    }
}
