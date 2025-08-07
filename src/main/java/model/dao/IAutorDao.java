
package model.dao;

import java.util.List;
import model.entities.Autor;

/**
 *
 * @author izabe
 */
public interface IAutorDao {
    void save (Autor autor);
    
    void update(String nome, String cidadeNatal);
    
    void delete(String nome);
    
    Autor find(String nome);
    List<Autor> findAll();
}
