/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.vista;
import es.izquierdofp.retrovid.modelo.Pelicula;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author Iñigo
 */
public class PeliculaColorRenderer extends DefaultTableCellRenderer{
       private static final  Color[] COLORES = {
        new Color(70, 110, 170), 
        new Color(60, 140, 90),  
        new Color(150, 80, 160),  
        new Color(170, 110, 50),  
        new Color(60, 140, 150)    
       };
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {

       JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
       
        if (!isSelected) {
            PeliculasTableModel modelo = (PeliculasTableModel) table.getModel();
            Pelicula p = modelo.getPelicula(table.convertColumnIndexToModel(row));
            label.setBackground(COLORES[p.getFormatoId()%COLORES.length]);
            label.setForeground(Color.white);
        }
       return label;
}}

