/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parcialfinal.ENTIDADES;

/**
 *
 * @author estudiante
 */
public class Cliente extends Usuario{
    private String email;

    public Cliente(String id, String usario, String nombre, String contraseña, String email) {
        super(id, usario, nombre, contraseña);
        this.email = email;
    }

    /**
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }
    
}
