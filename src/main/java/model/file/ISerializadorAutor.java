/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.file;

import java.util.List;
import model.entities.Autor;

/**
 *
 * @author izabe
 */
public interface ISerializadorAutor {
    String toFile(List<Autor> listaAutor);
    List<Autor> fromFile(String data);
}
