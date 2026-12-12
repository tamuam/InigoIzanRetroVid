/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.datos;

import es.izquierdofp.retrovid.modelo.Valoracion;
import java.util.*;
import java.sql.*;

/**
 *
 * @author 2DAM
 */
public class ValoracionDAO {
    public List<Valoracion> listar(){
        List<Valoracion> lista = new ArrayList<>();
        String sql = "select id, pelicula_id, socio_id, puntuacion, comentario, fecha from valoracion order by id asc";
        
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Valoracion v = new Valoracion();
                v.setId(rs.getInt("id"));
                v.setPeliculaId(rs.getInt("pelicula_id"));
                v.setSocioId(rs.getInt("socio_id"));
                v.setPuntuacion(rs.getInt("puntuacion"));
                v.setComentario(rs.getString("comentario"));
                v.setFecha(rs.getString("fecha"));
                lista.add(v);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public Valoracion obtener(int id){
        Valoracion objeto = null;
        String sql = "select id, pelicula_id, socio_id, puntuacion, comentario, fecha from valoracion where id = ?";
        
        try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, id);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                objeto = new Valoracion();
                objeto.setId(rs.getInt("id"));
                objeto.setPeliculaId(rs.getInt("pelicula_id"));
                objeto.setSocioId(rs.getInt("socio_id"));
                objeto.setPuntuacion(rs.getInt("puntuacion"));
                objeto.setComentario(rs.getString("comentario"));
                objeto.setFecha(rs.getString("fecha"));
            }
        }

        } catch (SQLException e) {
            e.printStackTrace();
            }
        return objeto;
    }
    
    public List<Valoracion> listarPorPelicula(int id){
        List<Valoracion> lista = new ArrayList<>();
        String sql = "select id, pelicula_id, socio_id, puntuacion, comentario, fecha from valoracion where pelicula_id = ? order by fecha desc";
        
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Valoracion v = new Valoracion();
                v.setId(rs.getInt("id"));
                v.setPeliculaId(rs.getInt("pelicula_id"));
                v.setSocioId(rs.getInt("socio_id"));
                v.setPuntuacion(rs.getInt("puntuacion"));
                v.setComentario(rs.getString("comentario"));
                v.setFecha(rs.getString("fecha"));
                lista.add(v);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public double media(int id){
        double media = 0.0;
        String sql = "select avg(puntuacion) as media from valoracion where pelicula_id = ?";
        
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    media = rs.getDouble("media");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return media;
    }
    
    
    public int contar() {
    int contador =  0;
    String sql = "select count(id) as total from valoracion";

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
    
    public boolean eliminar(int id) {
    String sql = "delete from valoracion where id = ?";
    try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, id);
        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
        }
    }

    public boolean actualizar(Valoracion a){
        if (a == null) {
            return false;
        }
        
        String sql = "update valoracion set puntuacion = ?, comentario = ?, fecha = ? where id = ? ";
        
        try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, a.getPuntuacion());
        ps.setString(2, a.getComentario());
        ps.setString(3, a.getFecha());
        ps.setInt(4, a.getId());

       
        if (ps.executeUpdate() > 0) {
            return true;
        }
       
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
        }
         return false;
        
    }
    
    public int insertar(Valoracion objeto){
        int id = -1;
        if (objeto == null) {
            return id;
        }
        
        String sqlComprobar = "select count(*) from alquiler where socio_id = ? and pelicula_id = ?";
        
        String sql = "insert into valoracion (pelicula_id, socio_id, puntuacion, comentario, fecha) values (?, ?, ?, ?, ?)";
        
        try(Connection c = DatabaseManager.getConnection()){
            
            try (PreparedStatement psConp = c.prepareStatement(sqlComprobar)) {
                psConp.setInt(1, objeto.getSocioId());
                psConp.setInt(2, objeto.getPeliculaId());
                try (ResultSet rsCheck = psConp.executeQuery()) {
                    if (rsCheck.next() && rsCheck.getInt(1) == 0) {
                        return -1;
                    }
                }
            }
               
           try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, objeto.getPeliculaId());
                    ps.setInt(2, objeto.getSocioId());
                    ps.setInt(3, objeto.getPuntuacion());
                    ps.setString(4, objeto.getComentario());
                    ps.setString(5, objeto.getFecha());
                    
                   if ( ps.executeUpdate() > 0) {
                        try (ResultSet rs = ps.getGeneratedKeys()) {
                            while (rs.next()) {
                                id = rs.getInt(1);
                                objeto.setId(id);
                            }
                        }
                    }
                }
           }catch (Exception e) {
                    return id;
           }
        return id;
    }
}
