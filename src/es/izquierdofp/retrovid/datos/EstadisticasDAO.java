/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.datos;
import es.izquierdofp.retrovid.modelo.Alquiler;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author 2DAM
 */
public class EstadisticasDAO {
    
    public int alquileresActivos() {
    int contador =  0;
    String sql = "select count(id) as total from alquiler where fecha_devolucion is null";

    try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                contador = rs.getInt("total");
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return contador;
    }
    
    public int retrasados(String hoy) {
    int contador = 0;
    LocalDate.parse(hoy);
    String sql = "select count(*)as total from alquiler where fecha_devolucion is null and fecha_prevista < ?";

    try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, hoy);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                contador = rs.getInt("total");
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return contador;
    }
}
