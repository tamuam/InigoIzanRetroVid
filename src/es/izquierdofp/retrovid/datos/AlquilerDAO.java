/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.datos;

import es.izquierdofp.retrovid.modelo.Alquiler;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
/**
 *
 * @author 2DAM
 */
public class AlquilerDAO {
     public List<Alquiler> listar() {
        List<Alquiler> lista = new ArrayList<>();
        String sql = "select * from alquiler order by fecha_alquiler desc";
        try (
        Connection c = DatabaseManager.getConnection();
        PreparedStatement ps = c.prepareStatement(sql);
	ResultSet rs = ps.executeQuery()){
        
        while (rs.next()) {
            int id = rs.getInt("id");
            int socioId = rs.getInt("socio_id");
            int peliculaId = rs.getInt("pelicula_id");
            String fechaAlquiler = rs.getString("fecha_alquiler");
            String fechaPrevista = rs.getString("fecha_prevista");
            String fechaDevolucion = rs.getString("fecha_devolucion");
            Alquiler objeto = new Alquiler(id, socioId, peliculaId, fechaAlquiler, fechaPrevista, fechaDevolucion);
            lista.add(objeto);
            }
        }catch( SQLException e){
                 e.printStackTrace();
             }
            return lista;
        }
        
        
     public Alquiler obtener(int idP) {
        Alquiler objeto = null;
        String sql = "select * from alquiler where id = ? ";
        try (
        Connection c = DatabaseManager.getConnection();
        PreparedStatement ps = c.prepareStatement(sql)){
        ps.setInt(1, idP);
  
        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                int id = rs.getInt("id");
            int socioId = rs.getInt("socio_id");
            int peliculaId = rs.getInt("pelicula_id");
            String fechaAlquiler = rs.getString("fecha_alquiler");
            String fechaPrevista = rs.getString("fecha_prevista");
            String fechaDevolucion = rs.getString("fecha_devolucion");
            objeto = new Alquiler(id, socioId, peliculaId, fechaAlquiler, fechaPrevista, fechaDevolucion);
            }
	        }
        }catch( SQLException e){
                 e.printStackTrace();
             }
            return objeto;
        }
}
