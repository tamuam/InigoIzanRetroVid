/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.datos;
import es.izquierdofp.retrovid.modelo.Alquiler;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author 2DAM
 */
public class EstadisticasDAO {
    
    public int alquileresActivos() {
    int contador =  0;
    String sql = "select count(*) as total from alquiler where fecha_devolucion is null";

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
        try {
            LocalDate.parse(hoy);
        } catch (Exception e) {
            return contador;
        }
    String sql = "select count(*) as total from alquiler where fecha_devolucion is null and fecha_prevista < ?";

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
    
    public Map<String, Integer> topPeliculas(int i) {
        Map<String, Integer> lista = new LinkedHashMap<>();
        
        String sql = "select p.titulo, count(*) as total from pelicula p join alquiler a on p.id = a.pelicula_id group by p.titulo order by total desc limit ?";
    
        try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, i);
        
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String titulo = rs.getString("titulo");
                int total = rs.getInt("total");
                lista.put(titulo, total);
            }
        }
    }catch (SQLException e) {
        e.printStackTrace();
    }
    return lista;
    }
}