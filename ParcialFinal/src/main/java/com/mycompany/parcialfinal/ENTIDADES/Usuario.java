/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parcialfinal.ENTIDADES;

/**
 *
 * @author estudiante
 */
public class Usuario {
    private String id;
    private String usario;
    private String nombre;
    private String contraseña;

    public Usuario(String id, String usario, String nombre, String contraseña) {
        this.id = id;
        this.usario = usario;
        this.nombre = nombre;
        this.contraseña = contraseña;
    }

    /**
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * @return the usario
     */
    public String getUsario() {
        return usario;
    }

    /**
     * @param usario the usario to set
     */
    public void setUsario(String usario) {
        this.usario = usario;
    }

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the contraseña
     */
    public String getContraseña() {
        return contraseña;
    }

    /**
     * @param contraseña the contraseña to set
     */
    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    
    
    
    
    
}
