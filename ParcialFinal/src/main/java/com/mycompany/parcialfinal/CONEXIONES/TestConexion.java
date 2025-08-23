/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parcialfinal.CONEXIONES;

import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author estudiante
 */

public class TestConexion {
    public static void main(String[] args) {
        try {
            Connection conn = conexionBaseDatos.obtenerConexion();
            System.out.println("¡Conexión exitosa a SQL Server!");
            conn.close();
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}
