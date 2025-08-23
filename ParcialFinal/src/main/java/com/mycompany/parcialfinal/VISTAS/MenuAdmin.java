/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parcialfinal.VISTAS;

import javax.swing.JFrame;

/**
 *
 * @author estudiante
 */
import javax.swing.*;
public class MenuAdmin extends JFrame{
    private JButton btnProductos, btnCategorias, btnClientes, btnPedidos, btnConsultaPedidos, btnSalir;

    public MenuAdmin() {
        setTitle("Panel Administrador - MegigiWorld");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        btnProductos = new JButton("Gestión de Productos");
        btnCategorias = new JButton("Gestión de Categorías");
        btnClientes = new JButton("Gestión de Clientes");
        btnPedidos = new JButton("Crear Pedido");
        btnConsultaPedidos = new JButton("Consulta de Pedidos");
        btnSalir = new JButton("Cerrar Sesión");

        add(btnProductos);
        add(btnCategorias);
        add(btnClientes);
        add(btnPedidos);
        add(btnConsultaPedidos);
        add(btnSalir);

        // Acciones
        btnProductos.addActionListener(e -> new FormularioProducto());
        btnCategorias.addActionListener(e -> new FormularioCategoria());
        btnClientes.addActionListener(e -> new FormularioCliente()); // crea este si no lo tienes aún
        btnPedidos.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog(this, "Ingrese ID del cliente para hacer el pedido:");
            try {
                int idCliente = Integer.parseInt(idStr);
                new FormularioPedido(idCliente);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID inválido.");
            }
        });
        btnConsultaPedidos.addActionListener(e -> new ConsultaPedidos(true));
        btnSalir.addActionListener(e -> {
            this.dispose();
            new LoginRol();  // Vuelve al login
        });

        setVisible(true);
    }
}
