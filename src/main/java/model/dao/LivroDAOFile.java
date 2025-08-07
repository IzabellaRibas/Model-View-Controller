
package model.dao;

import java.util.List;
import model.entities.Autor;
import model.entities.Livro;
import model.file.FilePersistence;
import model.file.SerializadorJSONLivro;
import model.file.ISerializadorLivro;

/**
 *
 * @author izabe
 */
public class LivroDAOFile implements ILivroDao {
    private ISerializadorLivro serializador = new SerializadorJSONLivro();
    private FilePersistence filePersistence = new FilePersistence();
    private String caminhoArquivo;
    
    public LivroDAOFile(String caminhoArquivo){
        this.caminhoArquivo = caminhoArquivo;
        
    }
    
    @Override
    public void save(Livro livro) {
        List<Livro> listaLivro = findAll();
        listaLivro.add(livro);
        
        String csvData = serializador.toFile(listaLivro);
        filePersistence.saveToFile(csvData, caminhoArquivo);
        System.out.println("Livro salvo no arquivo");
    }

    @Override
    public void update(String titulo, Autor autor, int anoPublicacao) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void delete(String titulo) {
        Livro livroExcluir = this.find(titulo);
        if(livroExcluir != null){
            List<Livro> listaLivro = this.findAll();
            listaLivro.remove(livroExcluir);
            
            String csvData = serializador.toFile(listaLivro);
            filePersistence.saveToFile(csvData, caminhoArquivo);
            System.out.println("Livro removido");
        }
    }

    @Override
    public Livro find(String titulo) {
        List<Livro> listaLivro = this.findAll();
        
        for(Livro l : listaLivro){
            if(l.getTitulo().equalsIgnoreCase(titulo)){
                return l;
            }
           
        }
         return null;
    }

    @Override
    public List<Livro> findAll() {
        String csvData = filePersistence.loadFromFile(caminhoArquivo);
        return serializador.fromFile(csvData);
    }
    
}
