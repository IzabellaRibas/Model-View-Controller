/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.dao.ILivroDao;

/**
 *
 * @author izabe
 */
public class BibliotecaController {
    private ILivroDao repositorio;

    public BibliotecaController(ILivroDao repositorio) {
        this.repositorio = repositorio;
    }
    
    
}
