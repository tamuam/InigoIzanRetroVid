/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.vista;


import es.izquierdofp.retrovid.modelo.Alquiler;
import java.awt.Color;
import java.awt.Component;
import java.time.LocalDate;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author Iñigo
 */
public class AlquilerColorRenderer extends DefaultTableCellRenderer{

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) 
    {
       JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
       
        if (!isSelected) {
           label.setBackground(table.getBackground());
           label.setForeground(table.getForeground());
        }
        AlquileresTableModel modelo = (AlquileresTableModel) table.getModel();
        Alquiler a  = modelo.getAlquiler(table.convertRowIndexToModel(row));
        String hoy = LocalDate.now().toString();
        
        if (a.getFechaDevolucion()!=null) {
            label.setForeground(Color.GRAY);
        }else if (a.getFechaPrevista().compareTo(hoy)<0) {
            label.setBackground(new Color(200,60,60));
            label.setForeground(Color.WHITE);
            
    
}else if (a.getFechaPrevista().equals(hoy)) {
              label.setBackground(new Color(235,150,30));
                label.setForeground(Color.BLACK);
        }
           return label; 
        }
            
        
        
    }
    

