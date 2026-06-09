package com.restaurant.model;

public class PedidoDelivery {
    private int id;
    private String cliente;
    private String direccion;
    private String telefono;
    private String estado; // PENDIENTE, EN_PREPARACION, EN_CAMINO, ENTREGADO
    private String pedido;
    private double total;
    
    // Constructor vacío
    public PedidoDelivery() {
    }
    
    // Constructor con parámetros
    public PedidoDelivery(int id, String cliente, String direccion, String telefono, String estado, String pedido, double total) {
        this.id = id;
        this.cliente = cliente;
        this.direccion = direccion;
        this.telefono = telefono;
        this.estado = estado;
        this.pedido = pedido;
        this.total = total;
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
    
    public String getDireccion() {
        return direccion;
    }
    
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public String getPedido() {
        return pedido;
    }
    
    public void setPedido(String pedido) {
        this.pedido = pedido;
    }
    
    public double getTotal() {
        return total;
    }
    
    public void setTotal(double total) {
        this.total = total;
    }
}