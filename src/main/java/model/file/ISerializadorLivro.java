
package model.file;

import java.util.List;
import model.entities.Livro;

/**
 *
 * @author izabe
 */
public interface ISerializadorLivro {
    String toFile(List<Livro> livros);
    
    List<Livro> fromFile(String data);
}
