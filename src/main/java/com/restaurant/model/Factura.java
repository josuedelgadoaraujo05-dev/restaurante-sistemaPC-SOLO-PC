package com.restaurant.model;

import java.util.Date;

public class Factura {
    private int id;
    private String cliente;
    private Date fecha;
    private double total;
    private String detalles;
    private String tipo; // MESA o DELIVERY
    
    // Constructor vacío
    public Factura() {
    }
    
    // Constructor con parámetros
    public Factura(int id, String cliente, Date fecha, double total, String detalles, String tipo) {
        this.id = id;
        this.cliente = cliente;
        this.fecha = fecha;
        this.total = total;
        this.detalles = detalles;
        this.tipo = tipo;
    }
    
    // Getters y Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getCliente() {
        return cliente;
    }
    
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
    
    public Date getFecha() {
        return fecha;
    }
    
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    
    public double getTotal() {
        return total;
    }
    
    public void setTotal(double total) {
        this.total = total;
    }
    
    public String getDetalles() {
        return detalles;
    }
    
    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}