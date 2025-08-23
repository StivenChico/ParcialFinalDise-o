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
import java.awt.GridLayout;
import javax.swing.*;
//import java.awt.*;
import java.sql.*;
import java.util.*;
public class FormularioPedido extends JFrame{
    private JTextField txtIdCliente;
    private JTextField txtProductoId, txtCantidad;
    private JButton btnAgregar, btnFinalizar;
    private JTextArea areaDetalle;
    private List<PedidoItem> carrito = new ArrayList<>();

    public FormularioPedido(int idCliente) {
        setTitle("Crear Pedido - MegigiWorld");
        setSize(450, 500);
        setLayout(new GridLayout(6, 2, 5,5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtIdCliente = new JTextField(String.valueOf(idCliente));
        txtIdCliente.setEditable(false);
        txtProductoId = new JTextField();
        txtCantidad = new JTextField();
        btnAgregar = new JButton("Agregar");
        btnFinalizar = new JButton("Finalizar Pedido");
        areaDetalle = new JTextArea(10, 30);
        JScrollPane scroll = new JScrollPane(areaDetalle);

        add(new JLabel("ID Cliente:")); add(txtIdCliente);
        add(new JLabel("ID Producto:")); add(txtProductoId);
        add(new JLabel("Cantidad:")); add(txtCantidad);
        add(btnAgregar); add(btnFinalizar);
        add(new JLabel("Detalle de pedido:")); add(scroll);

        btnAgregar.addActionListener(e -> agregarProducto());
        btnFinalizar.addActionListener(e -> finalizarPedido());

        setVisible(true);
    }

    private void agregarProducto() {
        try {
            int idProd = Integer.parseInt(txtProductoId.getText().trim());
            int cant = Integer.parseInt(txtCantidad.getText().trim());
            carrito.add(new PedidoItem(idProd, cant));
            areaDetalle.append("Producto ID: " + idProd + " x " + cant + "\n");
            txtProductoId.setText("");
            txtCantidad.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Datos invalidos.");
        }
    }

    private void finalizarPedido() {
        if (carrito.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Carrito vacío.");
            return;
        }
        try (Connection conn = conexionBaseDatos.obtenerConexion()) {
            conn.setAutoCommit(false);

            String sqlPedido = "INSERT INTO Pedido (fecha, total, id_cliente) VALUES (GETDATE(), ?, ?)";
            PreparedStatement psPed = conn.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS);
            double total = carrito.stream().mapToDouble(item -> {
                try (PreparedStatement st = conn.prepareStatement("SELECT precio FROM Producto WHERE id_producto = ?")) {
                    st.setInt(1, item.productoId);
                    ResultSet rs = st.executeQuery();
                    return rs.next() ? rs.getDouble(1) * item.cantidad : 0;
                } catch (SQLException ex) {
                    return 0.0;
                }
            }).sum();
            psPed.setDouble(1, total);
            psPed.setInt(2, Integer.parseInt(txtIdCliente.getText()));
            psPed.executeUpdate();

            ResultSet keys = psPed.getGeneratedKeys();
            if (keys.next()) {
                int idPedido = keys.getInt(1);
                String sqlItem = "INSERT INTO PedidoProducto (id_pedido, id_producto, cantidad) VALUES (?,?,?)";
                for (PedidoItem item : carrito) {
                    PreparedStatement psItem = conn.prepareStatement(sqlItem);
                    psItem.setInt(1, idPedido);
                    psItem.setInt(2, item.productoId);
                    psItem.setInt(3, item.cantidad);
                    psItem.executeUpdate();
                }
                conn.commit();
                JOptionPane.showMessageDialog(this, "Pedido finalizado. Total: " + total);
                this.dispose();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar pedido: " + ex.getMessage());
        }
    }

    class PedidoItem {
        int productoId, cantidad;
        PedidoItem(int p, int c) {
            this.productoId = p;
            this.cantidad = c;
        }
    }

}
