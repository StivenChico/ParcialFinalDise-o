/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parcialfinal.CONEXIONES;

/**
 *
 * @author estudiante
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexionBaseDatos {
    private static final String URL = "jdbc:sqlserver://129.151.109.58:1433;databaseName=g8;encrypt=true;trustServerCertificate=true;";
    private static final String USUARIO = "user_g8"; //tu usuario
    private static final String CONTRASENA = "Pass_g8!"; // cambia esto

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
}

