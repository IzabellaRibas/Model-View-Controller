
package View.GUI.tableModel;

import model.entities.Autor;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author izabe
 */
public class TMCadAutor  extends AbstractTableModel{
    private List<Autor> listaAutor;
    private final int COL_NOME = 0;
    private final int COL_CIDADE_NATAL = 1;

    public TMCadAutor(List<Autor> listaAutor) {
        this.listaAutor = listaAutor;
    }
    
    
    
    @Override
    public int getRowCount() {
      return this.listaAutor.size();
    }

    @Override
    public int getColumnCount() {
        return 2;
    }

    public Autor getObejtoAutor(int row){
        return this.listaAutor.get(row);
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex){
        Autor a = this.listaAutor.get(rowIndex);
        if(columnIndex == COL_NOME){
            return a.getNome();
        }
        else if(columnIndex == COL_CIDADE_NATAL){
            return a.getCidadeNatal();
        }
        return "-";
    }
    
    @Override
    public String getColumnName(int columnIndex){
        if(columnIndex == COL_NOME){
            return "Nome";
        }
        else if(columnIndex == COL_CIDADE_NATAL){
            return "Cidade natal";
        }
        
        return "";
    }
   
}
