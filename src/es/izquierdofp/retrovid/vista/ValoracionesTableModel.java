/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.vista;
import es.izquierdofp.retrovid.modelo.Valoracion;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;
 
/**
 *
 * @author Iñigo
 */
public class ValoracionesTableModel extends AbstractTableModel{
    private static final String[]COLS={"Socio","Puntuación","Comentario","Fecha"};
    
    private List<Valoracion>valoraciones;
    private Map<Integer,String> socios = new HashMap<>();

    public ValoracionesTableModel(List<Valoracion> valoraciones) {
        this.valoraciones = valoraciones;
    }
        public Valoracion getValoracion(int fila) {
        return valoraciones.get(fila);
    }
    public void setValoraciones(List<Valoracion>valoraciones){
        this.valoraciones= valoraciones;
        fireTableDataChanged();
    }
    public void setSocios(Map<Integer,String>socios){
        this.socios=socios;
                fireTableDataChanged();

    }
    @Override
    public int getRowCount() {
      return valoraciones.size();
    }

    @Override
    public int getColumnCount() {
        return COLS.length;
    }
    @Override 
    public String getColumnName(int col){
        return COLS[col];
    }
    @Override public boolean isCellEditable(int r, int c) {
     return false; }
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Valoracion v = valoraciones.get(rowIndex);
        return switch (columnIndex){
            case 0 -> socios.getOrDefault(v.getSocioId(), "?");
            case 1 -> v.getPuntuacion(); 
                 case 2 -> v.getComentario(); 
                      case 3 -> v.getFecha(); 
                      default -> "";
                     
                     
            
        };
    }
}
