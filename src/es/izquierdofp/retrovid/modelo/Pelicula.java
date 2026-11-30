/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.modelo;

/**
 *
 * @author 2DAM
 */
public class Pelicula {
        private int id;
        private String titulo;
        private String director;
        private int anio;
        private int formatoId;
        private int generoId;
        private int copias;
        private String caratula;

    public Pelicula() {
    }

    public Pelicula(String titulo, String director, int anio, int formatoId, int generoId, int copias, String caratula) {
        this.titulo = titulo;
        this.director = director;
        this.anio = anio;
        this.formatoId = formatoId;
        this.generoId = generoId;
        this.copias = copias;
        this.caratula = caratula;
    }
    
     
    
    public Pelicula(int id, String titulo, String director, int anio, int formatoId, int generoId, int copias, String caratula) {
        this.id = id;
        this.titulo = titulo;
        this.director = director;
        this.anio = anio;
        this.formatoId = formatoId;
        this.generoId = generoId;
        this.copias = copias;
        this.caratula = caratula;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getFormatoId() {
        return formatoId;
    }

    public void setFormatoId(int formatoId) {
        this.formatoId = formatoId;
    }

    public int getGeneroId() {
        return generoId;
    }

    public void setGeneroId(int generoId) {
        this.generoId = generoId;
    }

    public int getCopias() {
        return copias;
    }

    public void setCopias(int copias) {
        this.copias = copias;
    }

    public String getCaratula() {
        return caratula;
    }

    public void setCaratula(String caratula) {
        this.caratula = caratula;
    }

    @Override
    public String toString() {
        return "Pelicula{" + "id=" + id + ", titulo=" + titulo + ", director=" + director + ", anio=" + anio + ", formatoId=" + formatoId + ", generoId=" + generoId + ", copias=" + copias + ", caratula=" + caratula + '}';
    }
        
    
}