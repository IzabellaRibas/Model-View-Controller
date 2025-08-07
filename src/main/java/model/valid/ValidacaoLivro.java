/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.valid;

import controller.AutorController;
import model.entities.Autor;
import model.entities.Livro;
import model.exceptions.LivroException;

/**
 *
 * @author izabe
 */
public class ValidacaoLivro {
    private AutorController autorController ;
    public Livro validacao(String titulo, String anoPublicacao){
        Livro l = new Livro();
        
        if(titulo.isEmpty()){
            throw new LivroException("Error - Campo vazio: 'Titulo'");
        }
        l.setTitulo(titulo);

        
        if(anoPublicacao.isEmpty()){
            throw new LivroException("Error - Campo vazio: 'Ano publicacao'");
        }
        int ano = Integer.parseInt(anoPublicacao);
        l.setAnoPublicacao(ano);
        l.setAnoPublicacao(ano);
        
        return l;
    } 
}
