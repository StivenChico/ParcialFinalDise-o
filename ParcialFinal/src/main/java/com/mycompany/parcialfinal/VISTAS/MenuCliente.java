/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parcialfinal.VISTAS;

/**
 *
 * @author estudiante
 */
import javax.swing.*;
public class MenuCliente extends JFrame{
    private JButton btnHacerPedido, btnConsultarPedidos, btnSalir;
    private int idCliente;

    public MenuCliente(int idCliente) {
        this.idCliente = idCliente;

        setTitle("Panel Cliente - MegigiWorld");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        btnHacerPedido = new JButton("Hacer un Pedido");
        btnConsultarPedidos = new JButton("Ver Mis Pedidos");
        btnSalir = new JButton("Cerrar Sesión");

        add(btnHacerPedido);
        add(btnConsultarPedidos);
        add(btnSalir);

        // Acciones
        btnHacerPedido.addActionListener(e -> new FormularioPedido(idCliente));
        btnConsultarPedidos.addActionListener(e -> new ConsultaPedidos(false) {
            {
                // Establece el ID del cliente automáticamente si no es admin
                txtClienteId.setText(String.valueOf(idCliente));
                txtClienteId.setEditable(false);
            }
        });
        btnSalir.addActionListener(e -> {
            this.dispose();
            new LoginRol();  // Regresar al login
        });

        setVisible(true);
    }
}
