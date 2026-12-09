/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.datos;


import es.izquierdofp.retrovid.modelo.Genero;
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
public class GeneroDAO {
    public List<Genero> listar(){
        List<Genero> lista = new ArrayList<>();
        String sql = "select id, nombre from genero order by id asc";
        
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                lista.add(new Genero(id, nombre));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    public Genero obtener(int id){
        Genero objeto = null;
        String sql = "select id, nombre from genero where id = ?";
        
        try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, id);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                int formatoId = rs.getInt("id");
                String nombre = rs.getString("nombre");
                objeto = new Genero(formatoId, nombre);
            }
        }

        } catch (SQLException e) {
            e.printStackTrace();
            }
        return objeto;
    }
    
    public int insertar(Genero objeto){
        int id = -1;
        if (objeto == null ) {
            return id;
        }String sql = "insert into genero (nombre) values (?)";
        
        try(Connection c = DatabaseManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, objeto.getNombre());
                   if ( ps.executeUpdate() > 0) {
                        try (ResultSet rs = ps.getGeneratedKeys()) {
                            while (rs.next()) {
                                id = rs.getInt(1);
                                objeto.setId(id);
                            }
                        }
                    }
                } catch (Exception e) {
                    return id;
           }
        return id;
    }
    
    public boolean eliminar(int id) {
    String sql = "delete from genero where id = ?";
    try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, id);
        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
        }
    }
    
    public boolean actualizar(Genero a){
        if (a == null) {
            return false;
        }
        
        String sql = "update genero set nombre = ? where id = ?";
        
        try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, a.getNombre());
        ps.setInt(2, a.getId());

       
        if (ps.executeUpdate() > 0) {
            return true;
        }
       
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
        }
         return false;
        
    }
    
     public int contar() {
    int contador =  0;
    String sql = "select count(id) as total from genero";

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
}
