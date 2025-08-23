/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parcialfinal.VISTAS;

/**
 *
 * @author estudiante
 */
import com.mycompany.parcialfinal.CONEXIONES.conexionBaseDatos;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class FormularioCliente extends JFrame {

    private JButton btnGuardar;

    // campos: usuario, contraseña, nombre, email, direccion
    public FormularioCliente() {
        setTitle("Cliente - MegigiWorld");
        setSize(400, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 5, 5));
        setLocationRelativeTo(null);
        
        btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardarCliente());
        // btnConsultar similar a producto
        setVisible(true);
    }

    private void guardarCliente() {
        // 1) insertar en Usuario con rol cliente
        // 2) obtener id_usuario generado
        // 3) insertar en Cliente con ese id
    }

    private void guardarProducto() {
        // validaciones...
        try (Connection conn = conexionBaseDatos.obtenerConexion()) {
            String sql = "INSERT INTO Producto (nombre, precio, stock, id_categoria) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            // set params...
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Producto guardado.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
