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

public class FormularioCategoria extends JFrame{
    private JTextField txtNombre;
    private JButton btnGuardar, btnConsultar;
    private JTextArea areaConsulta;

    public FormularioCategoria() {
        setTitle("Categorías - MegigiWorld");
        setSize(350, 400);
        setLayout(new GridLayout(4, 2, 5, 5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtNombre = new JTextField();
        btnGuardar = new JButton("Guardar");
        btnConsultar = new JButton("Consultar");
        areaConsulta = new JTextArea(8, 20);
        JScrollPane scroll = new JScrollPane(areaConsulta);

        add(new JLabel("Nombre categoría:"));
        add(txtNombre);
        add(btnGuardar);
        add(btnConsultar);
        add(new JLabel("Resultados:"));
        add(scroll);

        btnGuardar.addActionListener(e -> guardarCategoria());
        btnConsultar.addActionListener(e -> consultarCategorias());

        setVisible(true);
    }

    private void guardarCategoria() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre no puede estar vacío.");
            return;
        }
        try (Connection conn = conexionBaseDatos.obtenerConexion()) {
            String sql = "INSERT INTO Categoria (nombre) VALUES (?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nombre);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Categoría guardada.");
            txtNombre.setText("");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void consultarCategorias() {
        areaConsulta.setText("");
        try (Connection conn = conexionBaseDatos.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Categoria")) {

            while (rs.next()) {
                areaConsulta.append("ID: " + rs.getInt("id_categoria") +
                                    ", Nombre: " + rs.getString("nombre") + "\n");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
