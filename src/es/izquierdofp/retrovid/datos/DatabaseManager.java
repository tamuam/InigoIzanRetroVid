package es.izquierdofp.retrovid.datos;

import java.io.File;
import java.sql.*;

public class DatabaseManager {
    private static final String CARPETA_BD = System.getProperty("user.home") + "/.retrovid";
    
    private static String urlbd(){
        new File(CARPETA_BD).mkdirs();
        return "jdbc:sqlite:" + CARPETA_BD + "/retrovid.db";
    }
    private static final String DB_URL = urlbd();
    
    public static Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(DB_URL);

        try (Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON");
        }

        return conn;                                    
    }
    public static void inicializar() {

        String sqlFormato = "CREATE TABLE IF NOT EXISTS formato (\n"
                + "  id      INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + "  nombre  TEXT    NOT NULL UNIQUE\n"
                + ");";

        String sqlGenero = "CREATE TABLE IF NOT EXISTS genero (\n"
                + "  id      INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + "  nombre  TEXT    NOT NULL UNIQUE\n"
                + ");";
        String sqlSocio = "CREATE TABLE IF NOT EXISTS socio (\n"
                + "  id        INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + "  nombre    TEXT    NOT NULL,\n"
                + "  email     TEXT    NOT NULL UNIQUE,\n"
                + "  telefono  TEXT,\n"
                + "  alta      TEXT    NOT NULL,                     -- AAAA-MM-DD\n"
                + "  vip       INTEGER NOT NULL DEFAULT 0 CHECK (vip IN (0,1)),\n"
                + "  foto      TEXT\n"
                + ");";
        String sqlPelicula = "CREATE TABLE IF NOT EXISTS pelicula (\n"
                + "                id          INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + "           titulo      TEXT    NOT NULL,\n"
                + "           director    TEXT    NOT NULL,\n"
                + "           anio        INTEGER NOT NULL CHECK (anio BETWEEN 1950 AND 2010),\n"
                + "           formato_id  INTEGER NOT NULL REFERENCES formato(id) ON DELETE RESTRICT,\n"
                + "           genero_id   INTEGER NOT NULL REFERENCES genero(id) ON DELETE RESTRICT,\n"
                + "           copias      INTEGER NOT NULL CHECK (copias >= 0),\n"
                + "        caratula    TEXT\n"
                + ");";
        String sqlAlquiler = "CREATE TABLE IF NOT EXISTS alquiler (\n"
                + "  id               INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + "  socio_id         INTEGER NOT NULL REFERENCES socio(id) ON DELETE CASCADE,\n"
                + "  pelicula_id      INTEGER NOT NULL REFERENCES pelicula(id) ON DELETE CASCADE,\n"
                + "  fecha_alquiler   TEXT    NOT NULL,              -- AAAA-MM-DD\n"
                + "  fecha_prevista   TEXT    NOT NULL,\n"
                + "  fecha_devolucion TEXT,                          -- NULL = no devuelta\n"
                + "  CHECK (fecha_prevista >= fecha_alquiler)\n"
                + ");";
        String sqlValoracion = "CREATE TABLE IF NOT EXISTS valoracion (\n"
                + "  id           INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + "  pelicula_id  INTEGER NOT NULL REFERENCES pelicula(id) ON DELETE CASCADE,\n"
                + "  socio_id     INTEGER NOT NULL REFERENCES socio(id) ON DELETE CASCADE,\n"
                + "  puntuacion   INTEGER NOT NULL CHECK (puntuacion BETWEEN 1 AND 5),\n"
                + "  comentario   TEXT,\n"
                + "  fecha        TEXT    NOT NULL,                  -- AAAA-MM-DD\n"
                + "  UNIQUE (pelicula_id, socio_id)\n"
                + ");";
        
             try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute(sqlFormato);
            stmt.execute(sqlGenero);
            stmt.execute(sqlSocio);
            stmt.execute(sqlPelicula);
            stmt.execute(sqlAlquiler);
            stmt.execute(sqlValoracion);
        } catch (SQLException e) {
            System.err.println("Error al inicializar BD: " + e.getMessage());
        }
         
        try (Connection c = getConnection();
            Statement st = c.createStatement()){
        if (!(hayDatos(c))) {
            
                insertarDatos(st);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    private static boolean hayDatos(Connection c){
        int total = 0;
        String sql = "select count(id) as total from formato";
        
        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                total = rs.getInt("total");
            }
        } catch (SQLException ex) {
            return false;
        }
        
            if (total > 0) {
                return true;
            }else{
                return false;
            }
            
    }
    
    
    private static void insertarDatos(Statement st){
    try {
            
            st.executeUpdate("insert into formato (nombre) values ('VHS')");
            st.executeUpdate("insert into formato (nombre) values ('Beta')");
            st.executeUpdate("insert into formato (nombre) values ('LaserDisc')");
            st.executeUpdate("insert into formato (nombre) values ('DVD')");
            
            st.executeUpdate("insert into genero (nombre) values ('Drama')");
            st.executeUpdate("insert into genero (nombre) values ('Comedia')");
            st.executeUpdate("insert into genero (nombre) values ('Terror')");
            st.executeUpdate("insert into genero (nombre) values ('Ciencia ficción')");
            st.executeUpdate("insert into genero (nombre) values ('Western')");

            st.executeUpdate("insert into socio (nombre, email, telefono, alta, vip, foto) values ('Ana García', 'ana.garcia@correo.es', '600111222', '2025-01-10', 1, null)");
            st.executeUpdate("insert into socio (nombre, email, telefono, alta, vip, foto) values ('Luis López', 'luis.lopez@correo.es', '600222333', '2025-02-14', 1, null)");
            st.executeUpdate("insert into socio (nombre, email, telefono, alta, vip, foto) values ('María Martín', 'maria.martin@correo.es', '600333444', '2025-03-01', 0, null)");
            st.executeUpdate("insert into socio (nombre, email, telefono, alta, vip, foto) values ('Carlos Ruiz', 'carlos.ruiz@correo.es', '600444555', '2025-03-18', 0, null)");
            st.executeUpdate("insert into socio (nombre, email, telefono, alta, vip, foto) values ('Lucía Pérez', 'lucia.perez@correo.es', '600555666', '2025-04-05', 0, null)");
            st.executeUpdate("insert into socio (nombre, email, telefono, alta, vip, foto) values ('Javier Gómez', 'javier.gomez@correo.es', '600666777', '2025-05-12', 0, null)");
            st.executeUpdate("insert into socio (nombre, email, telefono, alta, vip, foto) values ('Isabel Martín', 'isabel.martin@correo.es', '600777888', '2025-06-20', 0, null)");
            st.executeUpdate("insert into socio (nombre, email, telefono, alta, vip, foto) values ('Daniel Ruiz', 'daniel.ruiz@correo.es', '600888999', '2025-07-08', 0, null)");

            st.executeUpdate("insert into pelicula (titulo, director, anio, formato_id, genero_id, copias, caratula) values ('Psicosis', 'Alfred Hitchcock', 1960, 1, 3, 2, null)");
            st.executeUpdate("insert into pelicula (titulo, director, anio, formato_id, genero_id, copias, caratula) values ('Casablanca', 'Michael Curtiz', 1952, 2, 1, 2, null)");
            st.executeUpdate("insert into pelicula (titulo, director, anio, formato_id, genero_id, copias, caratula) values ('Alien', 'Ridley Scott', 1979, 3, 4, 2, null)");
            st.executeUpdate("insert into pelicula (titulo, director, anio, formato_id, genero_id, copias, caratula) values ('El apartamento', 'Billy Wilder', 1960, 4, 2, 2, null)");
            st.executeUpdate("insert into pelicula (titulo, director, anio, formato_id, genero_id, copias, caratula) values ('Centauros del desierto', 'John Ford', 1956, 1, 5, 2, null)");
            st.executeUpdate("insert into pelicula (titulo, director, anio, formato_id, genero_id, copias, caratula) values ('Toy Story', 'John Lasseter', 1995, 4, 5, 3, null)");
            st.executeUpdate("insert into pelicula (titulo, director, anio, formato_id, genero_id, copias, caratula) values ('El silencio de los corderos', 'Jonathan Demme', 1991, 4, 3, 2, null)");
            st.executeUpdate("insert into pelicula (titulo, director, anio, formato_id, genero_id, copias, caratula) values ('La vida es bella', 'Roberto Benigni', 1997, 2, 2, 2, null)");
            st.executeUpdate("insert into pelicula (titulo, director, anio, formato_id, genero_id, copias, caratula) values ('Blade Runner', 'Ridley Scott', 1982, 3, 4, 2, null)");
            st.executeUpdate("insert into pelicula (titulo, director, anio, formato_id, genero_id, copias, caratula) values ('El padrino', 'Francis Ford Coppola', 1972, 1, 1, 3, null)");
            
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (1, 1, '2026-11-24', '2026-11-30', null)");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (3, 3, '2026-11-27', '2026-12-03', null)");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (2, 2, '2026-09-12', '2026-09-16', '2026-09-15')");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (4, 4, '2026-09-25', '2026-09-29', '2026-09-28')");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (5, 5, '2026-10-03', '2026-10-07', '2026-10-06')");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (2, 6, '2026-12-09', '2026-12-16', null)");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (1, 7, '2026-09-10', '2026-09-14', '2026-09-14')");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (2, 8, '2026-09-18', '2026-09-22', '2026-09-24')");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (3, 9, '2026-09-20', '2026-09-24', '2026-09-24')");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (4, 10, '2026-09-25', '2026-09-29', '2026-09-28')");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (5, 1, '2026-10-01', '2026-10-05', '2026-10-05')");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (6, 2, '2026-10-03', '2026-10-07', '2026-10-06')");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (7, 3, '2026-10-10', '2026-10-14', '2026-10-16')");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (8, 4, '2026-10-15', '2026-10-19', '2026-10-19')");
            st.executeUpdate("insert into alquiler (socio_id, pelicula_id, fecha_alquiler, fecha_prevista, fecha_devolucion) values (6, 5, '2026-10-20', '2026-10-24', '2026-10-23')");

            
            st.executeUpdate("insert into valoracion (pelicula_id, socio_id, puntuacion, comentario, fecha) values (2, 2, 5, 'Muy buena.', '2026-09-17')");
            st.executeUpdate("insert into valoracion (pelicula_id, socio_id, puntuacion, comentario, fecha) values (4, 4, 4, 'Clásico divertido.', '2026-09-30')");
            st.executeUpdate("insert into valoracion (pelicula_id, socio_id, puntuacion, comentario, fecha) values (5, 5, 2, 'Gran western.', '2026-10-08')");
            st.executeUpdate("insert into valoracion (pelicula_id, socio_id, puntuacion, comentario, fecha) values (1, 1, 1, 'Mantiene la tensión.', '2026-12-01')");
            st.executeUpdate("insert into valoracion (pelicula_id, socio_id, puntuacion, comentario, fecha) values (3, 3, 4, 'Muy lograda.', '2026-12-04')");
            st.executeUpdate("insert into valoracion (pelicula_id, socio_id, puntuacion, comentario, fecha) values (7, 1, 2, 'Muy inquietante.', '2026-09-15')");
            st.executeUpdate("insert into valoracion (pelicula_id, socio_id, puntuacion, comentario, fecha) values (8, 2, 5, 'Un clásico de siempre.', '2026-09-25')");
            st.executeUpdate("insert into valoracion (pelicula_id, socio_id, puntuacion, comentario, fecha) values (9, 3, 4, 'Emocionante de principio a fin.', '2026-09-25')");
            st.executeUpdate("insert into valoracion (pelicula_id, socio_id, puntuacion, comentario, fecha) values (10, 4, 3, 'Gran historia y ambientación.', '2026-09-30')");
            st.executeUpdate("insert into valoracion (pelicula_id, socio_id, puntuacion, comentario, fecha) values (1, 5, 5, 'Imprescindible.', '2026-10-06')");
            
        }catch(SQLException e){
            e.printStackTrace();
            }
        }
    }

