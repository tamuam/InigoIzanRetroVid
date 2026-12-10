/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.vista;

import es.izquierdofp.retrovid.modelo.Socio;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Iñigo
 */
public class SociosTableModel extends AbstractTableModel {

    private static final String[] COLS = {"Nombre", "Email", "Teléfono", "Alta", "VIP"};

    private List<Socio> socios;

    @Override
    public int getRowCount() {
        return socios.size();
    }

    public SociosTableModel(List<Socio> socios) {
        this.socios = socios;
    }

    public Socio getSocio(int fila) {
        return socios.get(fila);
    }

    public void setSocios(List<Socio> socios) {
        this.socios = socios;
        fireTableDataChanged();
    }

    @Override
    public int getColumnCount() {
        return COLS.length;
    }

    @Override
    public String getColumnName(int col) {
        return COLS[col];
    }

    @Override
    public boolean isCellEditable(int r, int c) {
        return false;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Socio s = socios.get(rowIndex);
        return switch (columnIndex) {
            case 0 ->
                s.getNombre();
            case 1 ->
                s.getEmail();
            case 2 ->
                s.getTelefono();
            case 3 ->
                s.getAlta();
            case 4 ->
                s.isVip() ? "si" : "no";
            default ->
                "";

        };
    }

}
