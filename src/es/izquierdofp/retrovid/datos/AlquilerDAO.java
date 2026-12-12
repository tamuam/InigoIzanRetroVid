/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.datos;

import es.izquierdofp.retrovid.modelo.Alquiler;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import java.time.LocalDate;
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
     
    public int insertar(Alquiler a) {
        int limite = 0;
        int id = -1;
        LocalDate fechaAlq = null;
        LocalDate fechaPre = null;
        if (!(a == null || a.getFechaPrevista()==null || a.getFechaAlquiler()==null)) {
                fechaAlq = LocalDate.parse(a.getFechaAlquiler());
                fechaPre = LocalDate.parse(a.getFechaPrevista());
               
                String sqlSocio = "select vip from socio where id = ?";
                String sqlCNT = "select count(*) from alquiler where socio_id = ? and fecha_devolucion is null";
                String sqlPeli = "select copias_disponibles from pelicula where id = ?";
                String sqlResta = "update pelicula set copias_disponibles = copias_disponibles - 1 where id = ?";
                
            if (!(fechaPre.isBefore(fechaAlq))) {
                String sql = "insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (?, ?, ?, ?, ?)";
            
     
            try (Connection c = DatabaseManager.getConnection()){

                try (PreparedStatement psSocio = c.prepareStatement(sqlSocio)) {
                    psSocio.setInt(1, a.getSocioId());
                    try (ResultSet rs = psSocio.executeQuery()) {
                        if (!rs.next()) {
                            return id;
                        }
                        if (rs.getInt("vip") == 1) {
                            limite = 5;
                        } else {
                            limite = 3;
                        }
                    }
                }

                try (PreparedStatement psCnt = c.prepareStatement(sqlCNT)) {
                    psCnt.setInt(1, a.getSocioId());
                    try (ResultSet rs = psCnt.executeQuery()) {
                        if (rs.next() && rs.getInt(1) >= limite) {
                            return id;
                        }
                    }
                }

                try (PreparedStatement psPeli = c.prepareStatement(sqlPeli)) {
                    psPeli.setInt(1, a.getPeliculaId());
                    try (ResultSet rs = psPeli.executeQuery()) {
                        if (!rs.next() || rs.getInt("copias_disponibles") <= 0) {
                            return id;
                        }
                    }
                }
                
                try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, a.getSocioId());
                    ps.setInt(2, a.getPeliculaId());
                    ps.setString(3, a.getFechaAlquiler());
                    ps.setString(4, a.getFechaPrevista());
                    ps.setString(5, a.getFechaDevolucion());

                    if(ps.executeUpdate() > 0){
                        try (ResultSet rs = ps.getGeneratedKeys()) {
                            while (rs.next()) {
                                id = rs.getInt(1);
                                a.setId(id);
                            }
                        }
                        try (PreparedStatement psUpd = c.prepareStatement(sqlResta)) {
                            psUpd.setInt(1, a.getPeliculaId());
                            psUpd.executeUpdate();
                        }
                    }
                    return id;
                } catch (Exception e) {
                    return id;
                }
              }catch (SQLException e) {
                e.printStackTrace();
                }
            } else {
                return id;
            }
        } else {
            return id;
        }
         return id;
    }
     
    public List<Alquiler> listarPorPelicula(int peliculaId) {
    List<Alquiler> lista = new ArrayList<>();
    String sql = "select * from alquiler where pelicula_id = ? order by fecha_alquiler desc";

    try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, peliculaId);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                int idSocio = rs.getInt("socio_id");
                int peliculaId2 = rs.getInt("pelicula_id");
                String fechaAlquiler = rs.getString("fecha_alquiler");
                String fechaPrevista = rs.getString("fecha_prevista");
                String fechaDevolucion = rs.getString("fecha_devolucion");
                Alquiler objeto = new Alquiler(id, idSocio, peliculaId2, fechaAlquiler, fechaPrevista, fechaDevolucion);
                lista.add(objeto);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
    }
    
    public List<Alquiler> listarPorSocio(int socioId) {
    List<Alquiler> lista = new ArrayList<>();
    String sql = "select * from alquiler where socio_id = ? order by fecha_alquiler desc";

    try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, socioId);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                int idSocio = rs.getInt("socio_id");
                int peliculaId = rs.getInt("pelicula_id");
                String fechaAlquiler = rs.getString("fecha_alquiler");
                String fechaPrevista = rs.getString("fecha_prevista");
                String fechaDevolucion = rs.getString("fecha_devolucion");
                Alquiler objeto = new Alquiler(id, idSocio, peliculaId, fechaAlquiler, fechaPrevista, fechaDevolucion);
                lista.add(objeto);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
    }
     
    public boolean devolver(int AlquilerId, String fecha) {
        String sql = "update alquiler set fecha_devolucion = ? where id = ? and fecha_devolucion is null";

    try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, fecha);
        ps.setInt(2, AlquilerId);

        if (ps.executeUpdate() > 0) {
            return true;
        }
        

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
        }
         return false;
    }
    
    public boolean actualizar(Alquiler a){
        if (a == null) {
            return false;
        }
        LocalDate fechaAlq = LocalDate.parse(a.getFechaAlquiler());
        LocalDate fechaPre = LocalDate.parse(a.getFechaPrevista());
        
        if (fechaPre.isBefore(fechaAlq)) {
            return false;
        }
        
        String sql = "update alquiler set socio_id = ?, pelicula_id = ?, fecha_alquiler = ?, fecha_prevista = ?, fecha_devolucion = ? where id = ?";
        
        try (Connection c = DatabaseManager.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, a.getSocioId());
        ps.setInt(2, a.getPeliculaId());
        ps.setString(3, a.getFechaAlquiler());
        ps.setString(4, a.getFechaPrevista());
        ps.setString(5, a.getFechaDevolucion());
        ps.setInt(6, a.getId());
        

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
    String sql = "select count(id) as total from alquiler";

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
    String sql = "delete from alquiler where id = ?";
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
