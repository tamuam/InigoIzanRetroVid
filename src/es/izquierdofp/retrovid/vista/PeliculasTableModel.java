/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.vista;

import es.izquierdofp.retrovid.modelo.Pelicula;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Iñigo
 */
public class PeliculasTableModel extends AbstractTableModel {

    
    private static final String[] COLS ={"Título","Director","Año","Formato","Género","Copias"};
    private List<Pelicula> peliculas;

    private Map<Integer,String> formatos = new HashMap<>();
    private Map<Integer,String> generos = new HashMap<>();
    public PeliculasTableModel(List<Pelicula> peliculas) {
        this.peliculas = peliculas;
    }
    
    public void setPeliculas(List<Pelicula>peliculas){
        this.peliculas = peliculas;
        fireTableDataChanged();
    }
    public void setCatalogos(Map<Integer,String>formatos,Map<Integer,String>generos){
        this.formatos=formatos;
        this.generos=generos;
        fireTableDataChanged();
    }
      @Override
    public String getColumnName(int col) {
        return COLS[col];
    }
    public Pelicula getPelicula(int fila){
        return peliculas.get(fila);
    }
    @Override
    public int getRowCount() {
        return peliculas.size();
    }

    @Override
    public int getColumnCount() {
        return COLS.length;
    }
     @Override 
     public boolean isCellEditable(int r, int c) { return false; }
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
       Pelicula p = peliculas.get(rowIndex);
       return switch(columnIndex){
           case 0 -> p.getTitulo();
                          case 1 -> p.getDirector();
           case 2 -> p.getAnio();
           case 3 -> formatos.getOrDefault(p.getFormatoId(),"?");
           case 4 -> generos.getOrDefault(p.getGeneroId(),"?");
           case 5 -> p.getCopias();
           default -> "";

       };
    }
    
}
