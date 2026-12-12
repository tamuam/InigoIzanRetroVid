/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.datos;

import es.izquierdofp.retrovid.modelo.Socio;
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
public class SocioDAO {
    
    public List<Socio> listar(){
        List<Socio> lista = new ArrayList<>();
        String sql = "select id, nombre, email, telefono, alta, vip, foto from socio order by nombre asc";
        
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String email = rs.getString("email");
                String telefono = rs.getString("telefono");
                String alta = rs.getString("alta");
                boolean vip = rs.getBoolean("vip");
                String foto = rs.getString("foto");
                lista.add(new Socio(id, nombre, email, telefono, alta, vip, foto));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    public List<Socio> buscar(String texto) {
        List<Socio> lista = new ArrayList<>();
        String sql = "select id, nombre, email, telefono, alta, vip, foto from socio where nombre like ? OR email like ? order by nombre asc";

        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            
            ps.setString(1, ("%" + texto + "%"));
            ps.setString(2, ("%" + texto + "%"));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Socio(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("email"),
                        rs.getString("telefono"),
                        rs.getString("alta"),
                        rs.getBoolean("vip"),
                        rs.getString("foto")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public Socio obtener(int id){
        Socio objeto = null;
        String sql = "select id, nombre, email, telefono, alta, vip, foto from socio where id = ?";
        
        try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, id);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                int idSocio = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String email = rs.getString("email");
                String telefono = rs.getString("telefono");
                String alta = rs.getString("alta");
                boolean vip = rs.getBoolean("vip");
                String foto = rs.getString("foto");               
                objeto = new Socio(idSocio, nombre, email, telefono, alta, vip, foto);
            }
        }

        } catch (SQLException e) {
            e.printStackTrace();
            }
        return objeto;
    }
    
    public int insertar(Socio objeto){
        int id = -1;
        if (objeto == null ) {
            return id;
        }
        String sql = "insert into socio (nombre, email, telefono, alta, vip, foto) values (?, ?, ?, ?, ?, ?)";
        
        try(Connection c = DatabaseManager.getConnection();
            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, objeto.getNombre());
                    ps.setString(2, objeto.getEmail());
                    ps.setString(3, objeto.getTelefono());
                    ps.setString(4, objeto.getAlta());
                    ps.setBoolean(5, objeto.isVip());
                    ps.setString(6, objeto.getFoto());
                   if ( ps.executeUpdate() > 0) {
                        try (ResultSet rs = ps.getGeneratedKeys()) {
                            while (rs.next()) {
                                id = rs.getInt(1);
                                objeto.setId(id);
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return id;
           }
        return id;
    }
    
    
    
    public boolean actualizar(Socio a){
        if (a == null) {
            return false;
        }
        
        String sql = "update socio set nombre = ?, email = ?, telefono = ?, alta = ?, vip = ?, foto = ? where id = ?";
        
        try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, a.getNombre());
        ps.setString(2, a.getEmail());
        ps.setString(3, a.getTelefono());
        ps.setString(4, a.getAlta());
        ps.setBoolean(5, a.isVip());
        ps.setString(6, a.getFoto());
        ps.setInt(7, a.getId());

       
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
    String sql = "select count(id) as total from socio";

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
    String sql = "delete from socio where id = ?";
    try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, id);
        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
        }
    }
}
