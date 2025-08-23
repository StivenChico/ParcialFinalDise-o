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

public class FormularioProducto extends JFrame{
    private JButton btnGuardar;
    private JButton btnConsultar;
    private JTextArea areaConsulta;
    public FormularioProducto() {
        setTitle("Productos - MegigiWorld");
        setSize(400, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6,2,5,5));
        setLocationRelativeTo(null);
        
        // inicializar componentes y añadir...
        btnGuardar =new JButton("Guardar");
        btnConsultar =new JButton("Consultar");
        btnGuardar.addActionListener(e -> guardarProducto());
        btnConsultar.addActionListener(e -> consultarProductos());
        setVisible(true);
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

    private void consultarProductos() {
        areaConsulta.setText("");
        try (Connection conn = conexionBaseDatos.obtenerConexion()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Producto");
            while (rs.next()) {
                areaConsulta.append("ID: " + rs.getInt("id_producto") +
                                   ", Nombre: " + rs.getString("nombre") +
                                   "\n");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
