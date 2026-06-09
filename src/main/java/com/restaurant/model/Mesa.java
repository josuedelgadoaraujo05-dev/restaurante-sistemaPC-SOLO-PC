package com.restaurant.model;

public class Mesa {
    private int id;
    private String nombre;
    private String estado; // LIBRE, OCUPADA, RESERVADA
    private int capacidad;
    private String pedidoActual;
    
    // Constructor
    public Mesa(int id, String nombre, String estado, int capacidad) {
        this.id = id;
        this.nombre = nombre;
        this.estado = estado;
        this.capacidad = capacidad;
        this.pedidoActual = "";
    }
    
    // Getters y Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public int getCapacidad() {
        return capacidad;
    }
    
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    
    public String getPedidoActual() {
        return pedidoActual;
    }
    
    public void setPedidoActual(String pedidoActual) {
        this.pedidoActual = pedidoActual;
    }
}