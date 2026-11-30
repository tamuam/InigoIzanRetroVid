/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.modelo;

/**
 *
 * @author 2DAM
 */
public class Valoracion {
    private int id;
    private int peliculaId;
    private int socioId;
    private int puntuacion;
    private String comentario;
    private String fecha;

    public Valoracion() {
    }

    public Valoracion(int id, int peliculaId, int socioId, int puntuacion, String comentario, String fecha) {
        this.id = id;
        this.peliculaId = peliculaId;
        this.socioId = socioId;
        this.puntuacion = puntuacion;
        this.comentario = comentario;
        this.fecha = fecha;
    }

    public Valoracion(int peliculaId, int socioId, int puntuacion, String comentario, String fecha) {
        this.peliculaId = peliculaId;
        this.socioId = socioId;
        this.puntuacion = puntuacion;
        this.comentario = comentario;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPeliculaId() {
        return peliculaId;
    }

    public void setPeliculaId(int peliculaId) {
        this.peliculaId = peliculaId;
    }

    public int getSocioId() {
        return socioId;
    }

    public void setSocioId(int socioId) {
        this.socioId = socioId;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Valoracion{" + "id=" + id + ", peliculaId=" + peliculaId + ", socioId=" + socioId + ", puntuacion=" + puntuacion + ", comentario=" + comentario + ", fecha=" + fecha + '}';
    }
    
    
}

// id (int), peliculaId (int), socioId (int), puntuacion (int), comentario (String), fecha (String)
