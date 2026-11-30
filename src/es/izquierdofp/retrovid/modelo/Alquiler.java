/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.modelo;

/**
 *
 * @author 2DAM
 */
public class Alquiler {
      private int id;
      private int socioInt;
      private int peliculaId;
      private String fechaAlquiler;
      private String fechaPrevista;
      private String fechaDevolucion;

    public Alquiler() {
    }

    public Alquiler(int socioInt, int peliculaId, String fechaAlquiler, String fechaPrevista, String fechaDevolucion) {
        this.socioInt = socioInt;
        this.peliculaId = peliculaId;
        this.fechaAlquiler = fechaAlquiler;
        this.fechaPrevista = fechaPrevista;
        this.fechaDevolucion = fechaDevolucion;
    }

    public Alquiler(int id, int socioInt, int peliculaId, String fechaAlquiler, String fechaPrevista, String fechaDevolucion) {
        this.id = id;
        this.socioInt = socioInt;
        this.peliculaId = peliculaId;
        this.fechaAlquiler = fechaAlquiler;
        this.fechaPrevista = fechaPrevista;
        this.fechaDevolucion = fechaDevolucion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSocioInt() {
        return socioInt;
    }

    public void setSocioInt(int socioInt) {
        this.socioInt = socioInt;
    }

    public int getPeliculaId() {
        return peliculaId;
    }

    public void setPeliculaId(int peliculaId) {
        this.peliculaId = peliculaId;
    }

    public String getFechaAlquiler() {
        return fechaAlquiler;
    }

    public void setFechaAlquiler(String fechaAlquiler) {
        this.fechaAlquiler = fechaAlquiler;
    }

    public String getFechaPrevista() {
        return fechaPrevista;
    }

    public void setFechaPrevista(String fechaPrevista) {
        this.fechaPrevista = fechaPrevista;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(String fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    @Override
    public String toString() {
        return "Alquiler{" + "id=" + id + ", socioInt=" + socioInt + ", peliculaId=" + peliculaId + ", fechaAlquiler=" + fechaAlquiler + ", fechaPrevista=" + fechaPrevista + ", fechaDevolucion=" + fechaDevolucion + '}';
    }
      
    
}