/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parcialfinal.ENTIDADES;

/**
 *
 * @author estudiante
 */
import java.util.Date;
import java.util.List;

public class pedido {
     private int id;
    private Date fecha;
    private double total;
    private int idCliente;
    private List<producto> productos;

    public pedido(int id, Date fecha, double total, int idCliente, List<producto> productos) {
        this.id = id;
        this.fecha = fecha;
        this.total = total;
        this.idCliente = idCliente;
        this.productos = productos;
    }
}
