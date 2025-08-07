
package controller;

import java.util.List;
import model.dao.IAutorDao;
import model.entities.Autor;
import model.valid.ValidacaoAutor;


/**
 *
 * @author izabe
 */
public class AutorController {
    private IAutorDao repositorio;

    public AutorController(IAutorDao repositorio) {
        this.repositorio = repositorio;
    }
    
    public void adicionarAutor(String nome, String cidadeNatal){
        ValidacaoAutor valid = new ValidacaoAutor();
        Autor novoAutor = valid.validacao(nome, cidadeNatal);
        repositorio.save(novoAutor);
    }
    
    public void removerAutor(String titulo){
        repositorio.delete(titulo);
    }
    
    public Autor buscarAutor(String titulo){
        return repositorio.find(titulo);
    }
    
    public List<Autor> listarAutores(){
        return repositorio.findAll();
    }
    
    public void atualizarAutor(String nomeAntigo,String nome, String cidadeNatal){
        this.removerAutor(nomeAntigo);
        this.adicionarAutor(nome, cidadeNatal);
    }
}
