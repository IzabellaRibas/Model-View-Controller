
package model.file;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.entities.Autor;
import model.entities.Livro;

import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

/**
 *
 * @author izabe
 */
public class SerializadorJSONLivro implements ISerializadorLivro{
    

    @Override
    public String toFile(List<Livro> livros) {
        try {
        
            ObjectMapper mapper = new ObjectMapper();
            String jsonString = mapper.writeValueAsString(livros);

            return jsonString;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
        }

        // Deserializa uma String no formato CSV para uma lista de livros
    @Override
        public List<Livro> fromFile(String jsonString) {
            try {
            ObjectMapper mapper = new ObjectMapper();
             
            List<Livro> livros = mapper.readValue(jsonString, new TypeReference<List<Livro>>() {});
           // GerenciadorProduto produtos = mapper.readValue(jsonString, GerenciadorProduto.class);
            
            return livros;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}