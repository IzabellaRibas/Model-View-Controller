
package controller;

import java.util.List;
import model.entities.Autor;
import model.entities.Livro;
import model.valid.ValidacaoLivro;
import model.dao.ILivroDao;

/**
 *
 * @author izabe
 */
public class LivroController {
    private ILivroDao repositorio;

    public LivroController(ILivroDao repositorio) {
        
        this.repositorio = repositorio;
    }
    
    
    public void adicionarLivro(String titulo, Autor autor, String anoPublicacao){
        ValidacaoLivro valid = new ValidacaoLivro();
        Livro novoLivro = valid.validacao(titulo,  anoPublicacao);
        novoLivro.setAutor(autor);
        repositorio.save(novoLivro);
    }
    
    public void removerLivro(String titulo){
        repositorio.delete(titulo);
    }
    
    public Livro buscarLivro(String titulo){
        return repositorio.find(titulo);
    }
    
    public List<Livro> listarLivros(){
        return repositorio.findAll();
    }
    
    public void atualizarLivro(String tituloLivroAntigo, String titulo,Autor autor, String anoPublicacao){
        
        this.removerLivro(tituloLivroAntigo);
        this.adicionarLivro(titulo,autor, anoPublicacao);
    }
}
