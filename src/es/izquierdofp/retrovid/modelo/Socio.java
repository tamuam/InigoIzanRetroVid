/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.modelo;

/**
 *
 * @author 2DAM
 */
public class Socio {
    private int id;
    private String nombre;
    private String email;
    private String telefono;
    private String alta;
    private boolean vip;
    private String foto;

    public Socio() {
    }

    public Socio(String nombre, String email, String telefono, String alta, boolean vip, String foto) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.alta = alta;
        this.vip = vip;
        this.foto = foto;
    }

    public Socio(int id, String nombre, String email, String telefono, String alta, boolean vip, String foto) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.alta = alta;
        this.vip = vip;
        this.foto = foto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getAlta() {
        return alta;
    }

    public void setAlta(String alta) {
        this.alta = alta;
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    @Override
    public String toString() {
        return "Socio{" + "id=" + id + ", nombre=" + nombre + ", email=" + email + ", telefono=" + telefono + ", alta=" + alta + ", vip=" + vip + ", foto=" + foto + '}';
    }
    
    
    
}
