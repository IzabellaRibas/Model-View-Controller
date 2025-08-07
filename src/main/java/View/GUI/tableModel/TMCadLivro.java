
package View.GUI.tableModel;

import model.entities.Livro;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author izabe
 */
public class TMCadLivro extends AbstractTableModel{
    private List<Livro> listaLivro;
    private final int COL_TITULO = 0;
    private final int COL_ANO_PUBLICACAO = 1;
    private final int COL_AUTOR = 2;
    
    public TMCadLivro(List<Livro> listaLivro){
        this.listaLivro = listaLivro;
    }

    @Override
    public int getRowCount() {
        return this.listaLivro.size();
    }

    @Override
    public int getColumnCount() {
        return 3;
    }
    
    public Livro getObjetoLivro(int row){
        return this.listaLivro.get(row);
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Livro l = this.listaLivro.get(rowIndex);
        if(columnIndex == COL_TITULO){
            return l.getTitulo();
        }
        else if(columnIndex == COL_ANO_PUBLICACAO){
            return l.getAnoPublicacao();
        }
        else if(columnIndex == COL_AUTOR){
            
            return l.getAutor().getNome();
        }
        return "-";
    }
    
    @Override
    public String getColumnName(int columnIndex){
        if(columnIndex == COL_TITULO){
            return "Titulo";
        }
        else if(columnIndex == COL_ANO_PUBLICACAO){
            return "Ano publicacao";
        }
        else if(columnIndex == COL_AUTOR){
            return "Autor";
        }
        return "";
    }
    
}
