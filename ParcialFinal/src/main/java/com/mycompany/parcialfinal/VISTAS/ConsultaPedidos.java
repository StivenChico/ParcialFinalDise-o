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
public class ConsultaPedidos extends JFrame {
    JTextField txtClienteId;
    private JButton btnConsultar;
    private JTextArea areaPedidos;

    public ConsultaPedidos(boolean esAdmin) {
        setTitle("Consulta Pedidos - MegigiWorld");
        setSize(450, 500);
        setLayout(new GridLayout(4, 1, 5,5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtClienteId = new JTextField();
        btnConsultar = new JButton("Consultar pedidos");
        areaPedidos = new JTextArea(15, 30);

        if (!esAdmin) {
            txtClienteId.setText("Mi ID"); // opcional: fija o visible
            txtClienteId.setEditable(false);
        }

        add(new JLabel("ID Cliente:"));
        add(txtClienteId);
        add(btnConsultar);
        add(new JScrollPane(areaPedidos));

        btnConsultar.addActionListener(e -> consultar());
        setVisible(true);
    }

    private void consultar() {
        areaPedidos.setText("");
        String sql = "SELECT P.id_pedido, P.fecha, P.total, PP.id_producto, PP.cantidad " +
                     "FROM Pedido P JOIN PedidoProducto PP ON P.id_pedido = PP.id_pedido " +
                     "WHERE P.id_cliente = ?";
        try (Connection conn = conexionBaseDatos.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, Integer.parseInt(txtClienteId.getText()));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                areaPedidos.append("Pedido ID: " + rs.getInt("id_pedido") +
                                  ", Fecha: " + rs.getDate("fecha") +
                                  ", Total: " + rs.getDouble("total") +
                                  ", Producto: " + rs.getInt("id_producto") +
                                  ", Cantidad: " + rs.getInt("cantidad") + "\n");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
