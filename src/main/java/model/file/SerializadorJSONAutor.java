
package model.file;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.StringReader;
import java.io.StringWriter;
import model.entities.Autor;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

/**
 *
 * @author izabe
 */
public class SerializadorJSONAutor implements ISerializadorAutor{
    @Override
    public String toFile(List<Autor> autores) {
        try {
            // Convertendo objeto filme para JSON 
            ObjectMapper mapper = new ObjectMapper();
            String jsonString = mapper.writeValueAsString(autores);

            return jsonString;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
        
    }

    // Deserializa uma String no formato CSV para uma lista de autores
    @Override
    public List<Autor> fromFile(String jsonString) {
        try {
            ObjectMapper mapper = new ObjectMapper();
             
            List<Autor> autores = mapper.readValue(jsonString, new TypeReference<List<Autor>>() {});
           // GerenciadorProduto produtos = mapper.readValue(jsonString, GerenciadorProduto.class);
            
            return autores;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }
}
