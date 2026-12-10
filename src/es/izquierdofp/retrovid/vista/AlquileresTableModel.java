/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.vista;

import javax.swing.table.AbstractTableModel;
import es.izquierdofp.retrovid.modelo.Alquiler;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 *
 * @author Iñigo
 */
public class AlquileresTableModel extends AbstractTableModel{

    private static final String[] COLS = {
        "Socio","Película","Fecha alquiler","Fecha prevista","Devolución"
    };
    private List<Alquiler>alquileres ;
    private Map<Integer,String> socios = new HashMap<>();
    private Map<Integer,String> peliculas = new HashMap<>();

    public AlquileresTableModel(List<Alquiler> alquileres) {
        this.alquileres = alquileres;
    }
    public void setAlquileres(List<Alquiler>alquileres){
        this.alquileres = alquileres;
        fireTableDataChanged();
    }
      public void setNombres( Map<Integer,String> socios,Map<Integer,String> peliculas){
        this.socios=socios;
        this.peliculas=peliculas;
        fireTableDataChanged();
    }
      public Alquiler getAlquiler(int fila){
          return alquileres.get(fila);
      }  
    @Override
    public int getRowCount() {
        return alquileres.size();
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
        return false;
    }
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Alquiler a = alquileres.get(rowIndex);
        return switch (columnIndex){
            case 0-> socios.getOrDefault(a.getSocioId(), "?");
            case 1 -> peliculas.getOrDefault(a.getPeliculaId(), "?");
            case 2 -> a.getFechaAlquiler();
            case 3 -> a.getFechaPrevista();
            case 4 -> a.getFechaDevolucion() == null ? "Pendiente": a.getFechaDevolucion();
            default -> "";
                
        };
    }
    
}


