/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import java.util.List;
import model.entities.Autor;
import model.file.FilePersistence;
import model.file.ISerializadorAutor;
import model.file.SerializadorJSONAutor;
import model.file.ISerializadorLivro;

/**
 *
 * @author izabe
 */
public class AutorDAOFile implements IAutorDao {
    //pq fez isso??
    private ISerializadorAutor serializador =  new SerializadorJSONAutor();
    private FilePersistence filePersistence = new FilePersistence();
    private String caminhoArquivo;

    public AutorDAOFile(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }
    
    @Override
    public void save(Autor autor) {
        List<Autor> listaAutor = findAll();
        listaAutor.add(autor);
        
        String csvData = serializador.toFile(listaAutor);
        filePersistence.saveToFile(csvData, caminhoArquivo);
        System.out.println("Autor salvo no arquivo");
    }

    @Override
    public void update(String nome, String cidadeNatal) {
        
    }

    @Override
    public void delete(String nome) {
        Autor autorExcluir = this.find(nome);
        if(autorExcluir != null){
            List<Autor> listaAutor = this.findAll();
            listaAutor.remove(autorExcluir);
            
            //nao netendi 
            String csvData = serializador.toFile(listaAutor);
            filePersistence.saveToFile(csvData, caminhoArquivo);
            System.out.println("Autor removido");
        }
    }

    @Override
    public Autor find(String nome) {
        List<Autor> listaAutor = this.findAll();
        
        for(Autor a : listaAutor){
            if(a.getNome().equalsIgnoreCase(nome)){
                return a;
            }
        }
        
        return null;
    }

    @Override
    public List<Autor> findAll() {
        String csvData = filePersistence.loadFromFile(caminhoArquivo);
        return serializador.fromFile(csvData);
    }
    
}
