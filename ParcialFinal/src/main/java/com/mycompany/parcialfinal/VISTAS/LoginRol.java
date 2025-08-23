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

public class LoginRol extends JFrame{
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnLogin;

    public LoginRol() {
        setTitle("Login - MegigiWorld");
        setSize(300, 180);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 5, 5));
        setLocationRelativeTo(null);

        txtUsuario = new JTextField();
        txtContrasena = new JPasswordField();
        btnLogin = new JButton("Entrar");

        add(new JLabel("Usuario:"));
        add(txtUsuario);
        add(new JLabel("Contraseña:"));
        add(txtContrasena);
        add(new JLabel());
        add(btnLogin);

        btnLogin.addActionListener(e -> intentarLogin());

        setVisible(true);
    }

    private void intentarLogin() {
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword()).trim();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Usuario y contraseña obligatorios.");
            return;
        }

        try (Connection conn = conexionBaseDatos.obtenerConexion()) {
            String sql = "SELECT U.id_usuario, R.nombre AS rol, " +
                         "C.nombre AS nombre_cliente, A.nombre AS nombre_admin " +
                         "FROM Usuario U " +
                         "JOIN Rol R ON U.id_rol = R.id_rol " +
                         "LEFT JOIN Cliente C ON U.id_usuario = C.id_cliente " +
                         "LEFT JOIN Admin A ON U.id_usuario = A.id_admin " +
                         "WHERE U.usuario = ? AND U.contrasena = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario);
            stmt.setString(2, contrasena);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String rol = rs.getString("rol");
                JOptionPane.showMessageDialog(this, "Bienvenido " + rol);
                this.dispose();
                if ("Admin".equalsIgnoreCase(rol)) {
                    new FormularioProducto();
                } else {
                    new FormularioCliente();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Credenciales incorrectas.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error de conexión: " + e.getMessage());
        }
    }
}
