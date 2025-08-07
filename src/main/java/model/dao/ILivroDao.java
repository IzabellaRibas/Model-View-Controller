/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import java.util.List;
import model.entities.Autor;
import model.entities.Livro;

/**
 *
 * @author izabe
 */
public interface ILivroDao {
    void save (Livro livro);
    
    void update(String titulo, Autor autor, int anoPublicacao);
    
    void delete(String titulo);
    Livro find(String titulo);
    
    List<Livro> findAll();
}
