/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.datos;

import es.izquierdofp.retrovid.modelo.Pelicula;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author 2DAM
 */
public class PeliculaDAO {
    public List<Pelicula> listar(){
        List<Pelicula> lista = new ArrayList<>();
        String sql = "select id, titulo, director, anio, formato_id, genero_id, copias, caratula from pelicula order by titulo asc";
        
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pelicula p = new Pelicula();
                p.setId(rs.getInt("id"));
                p.setTitulo(rs.getString("titulo"));
                p.setDirector(rs.getString("director"));
                p.setAnio(rs.getInt("anio"));
                p.setFormatoId(rs.getInt("formato_id"));
                p.setGeneroId(rs.getInt("genero_id"));
                p.setCopias(rs.getInt("copias"));
                p.setCaratula(rs.getString("caratula"));
                lista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    public List<Pelicula> buscar(String texto) {
        List<Pelicula> lista = new ArrayList<>();
        String sql = "select id, titulo, director, anio, formato_id, genero_id, copias, caratula from pelicula where titulo like ? or director like ? order by titulo asc";

        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            
            ps.setString(1, ("%" + texto + "%"));
            ps.setString(2, ("%" + texto + "%"));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pelicula p = new Pelicula();
                    p.setId(rs.getInt("id"));
                    p.setTitulo(rs.getString("titulo"));
                    p.setDirector(rs.getString("director"));
                    p.setAnio(rs.getInt("anio"));
                    p.setFormatoId(rs.getInt("formato_id"));
                    p.setGeneroId(rs.getInt("genero_id"));
                    p.setCopias(rs.getInt("copias"));
                    p.setCaratula(rs.getString("caratula"));
                    lista.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    public Pelicula obtener(int id){
        Pelicula objeto = null;
        String sql = "select id, titulo, director, anio, formato_id, genero_id, copias, caratula from pelicula where id = ?";
        
        try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, id);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                objeto = new Pelicula();
                objeto.setId(rs.getInt("id"));
                objeto.setTitulo(rs.getString("titulo"));
                objeto.setDirector(rs.getString("director"));
                objeto.setAnio(rs.getInt("anio"));
                objeto.setFormatoId(rs.getInt("formato_id"));
                objeto.setGeneroId(rs.getInt("genero_id"));
                objeto.setCopias(rs.getInt("copias"));
                objeto.setCaratula(rs.getString("caratula"));
            }
        }

        } catch (SQLException e) {
            e.printStackTrace();
            }
        return objeto;
    }
    
    public int contar() {
    int contador =  0;
    String sql = "select count(id) as total from pelicula";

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
    
    public List<Pelicula> buscarPorTitulo(String texto) {
    List<Pelicula> lista = new ArrayList<>();
        if (texto == null) {
            return null;
        }
    String sql = "select id, titulo, director, anio, formato_id, genero_id, copias, caratula from pelicula where lower(titulo) like ? ";

    try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, texto.toLowerCase());

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Pelicula p = new Pelicula();
                    p.setId(rs.getInt("id"));
                    p.setTitulo(rs.getString("titulo"));
                    p.setDirector(rs.getString("director"));
                    p.setAnio(rs.getInt("anio"));
                    p.setFormatoId(rs.getInt("formato_id"));
                    p.setGeneroId(rs.getInt("genero_id"));
                    p.setCopias(rs.getInt("copias"));
                    p.setCaratula(rs.getString("caratula"));
                    lista.add(p);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
    }
    
    public List<Pelicula> listarPorGenero(int id) {
    List<Pelicula> lista = new ArrayList<>();
    String sql = "select id, titulo, director, anio, formato_id, genero_id, copias, caratula from pelicula where genero_id = ? ";

    try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, id);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Pelicula p = new Pelicula();
                    p.setId(rs.getInt("id"));
                    p.setTitulo(rs.getString("titulo"));
                    p.setDirector(rs.getString("director"));
                    p.setAnio(rs.getInt("anio"));
                    p.setFormatoId(rs.getInt("formato_id"));
                    p.setGeneroId(rs.getInt("genero_id"));
                    p.setCopias(rs.getInt("copias"));
                    p.setCaratula(rs.getString("caratula"));
                    lista.add(p);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
    }
    
    public List<Pelicula> listarPorFormato(int id) {
    List<Pelicula> lista = new ArrayList<>();
    String sql = "select id, titulo, director, anio, formato_id, genero_id, copias, caratula from pelicula where formato_id = ?";

    try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, id);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Pelicula p = new Pelicula();
                p.setId(rs.getInt("id"));
                p.setTitulo(rs.getString("titulo"));
                p.setDirector(rs.getString("director"));
                p.setAnio(rs.getInt("anio"));
                p.setFormatoId(rs.getInt("formato_id"));
                p.setGeneroId(rs.getInt("genero_id"));
                p.setCopias(rs.getInt("copias"));
                p.setCaratula(rs.getString("caratula"));
                lista.add(p);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
    }
    
     public int insertar(Pelicula p){
        int id = -1;
        if (p == null) {
            return id;
        }
        
        String sql = "insert into pelicula (titulo, director, anio, formato_id, genero_id, copias, caratula) values (?, ?, ?, ?, ?, ?, ?)";
        
        try(Connection c = DatabaseManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, p.getTitulo());
                    ps.setString(2, p.getDirector());
                    ps.setInt(3, p.getAnio());
                    ps.setInt(4, p.getFormatoId());
                    ps.setInt(5, p.getGeneroId());
                    ps.setInt(6, p.getCopias());
                    ps.setString(7, p.getCaratula());
                   if ( ps.executeUpdate() > 0) {
                        try (ResultSet rs = ps.getGeneratedKeys()) {
                            while (rs.next()) {
                                id = rs.getInt(1);
                                p.setId(id);
                            }
                        }
                    }
                } catch (Exception e) {
                    return id;
           }
        return id;
    }
     
    public boolean eliminar(int id) {
    String sql = "delete from pelicula where id = ?";
    try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, id);
        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
        }
    }
    
    public boolean actualizar(Pelicula a){
        if (a == null) {
            return false;
        }
        
        String sql = "update pelicula set titulo = ?, director = ?, anio = ?, formato_id = ?, genero_id = ?, copias = ?, caratula = ? where id = ? ";
        
        try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, a.getTitulo().trim());
        ps.setString(2, a.getDirector().trim());
        ps.setInt(3, a.getAnio());
        ps.setInt(4, a.getFormatoId());
        ps.setInt(5, a.getGeneroId());
        ps.setInt(6, a.getCopias());
        ps.setString(7, a.getCaratula());
        ps.setInt(8, a.getId());

       
        if (ps.executeUpdate() > 0) {
            return true;
        }
       
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
        }
         return false;
        
    }
}
 
