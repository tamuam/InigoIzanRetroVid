package es.izquierdofp.retrovid.datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {

    private static final String DB_URL = "jdbc:sqlite:retrovid.db";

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
    }
}
