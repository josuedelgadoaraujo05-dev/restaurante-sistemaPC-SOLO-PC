package com.restaurant.service;

import com.restaurant.model.*;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class RestaurantService {
    private List<Mesa> mesas = new ArrayList<>();
    private List<PedidoDelivery> deliveries = new ArrayList<>();
    private List<Insumo> insumos = new ArrayList<>();
    private List<Factura> facturas = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(1);
    
    public RestaurantService() {
        // Datos iniciales de mesas
        mesas.add(new Mesa(1, "Mesa 1", "LIBRE", 4));
        mesas.add(new Mesa(2, "Mesa 2", "LIBRE", 2));
        mesas.add(new Mesa(3, "Mesa 3", "LIBRE", 6));
        mesas.add(new Mesa(4, "Mesa 4", "OCUPADA", 4));
        mesas.add(new Mesa(5, "Mesa 5", "RESERVADA", 8));
        mesas.add(new Mesa(6, "Mesa 6", "LIBRE", 2));
        
        // Datos iniciales de insumos
        insumos.add(new Insumo(1, "Tomate", 50, "kg", 10));
        insumos.add(new Insumo(2, "Queso", 30, "kg", 5));
        insumos.add(new Insumo(3, "Carne", 40, "kg", 8));
        insumos.add(new Insumo(4, "Pan", 100, "unidades", 20));
        insumos.add(new Insumo(5, "Cebolla", 25, "kg", 5));
        insumos.add(new Insumo(6, "Lechuga", 15, "kg", 3));
        
        // Datos iniciales de deliveries de ejemplo
        PedidoDelivery pedido1 = new PedidoDelivery(1, "Juan Pérez", "Calle 123", "555-0101", "EN_CAMINO", "2 pizzas, 1 gaseosa", 25.50);
        PedidoDelivery pedido2 = new PedidoDelivery(2, "María García", "Avenida 456", "555-0102", "PENDIENTE", "3 hamburguesas, papas fritas", 18.75);
        deliveries.add(pedido1);
        deliveries.add(pedido2);
        idCounter.set(3);
        
        // Datos iniciales de facturas de ejemplo
        Factura factura1 = new Factura(1, "Juan Pérez", new Date(), 25.50, "2 pizzas, 1 gaseosa", "DELIVERY");
        Factura factura2 = new Factura(2, "Carlos López", new Date(), 45.00, "Parrillada para 2", "MESA");
        facturas.add(factura1);
        facturas.add(factura2);
    }
    
    // Gestión de Mesas
    public List<Mesa> obtenerMesas() { 
        return mesas; 
    }
    
    public Mesa cambiarEstadoMesa(int id, String nuevoEstado) {
        for (Mesa mesa : mesas) {
            if (mesa.getId() == id) {
                mesa.setEstado(nuevoEstado);
                if (nuevoEstado.equals("LIBRE")) {
                    mesa.setPedidoActual("");
                }
                return mesa;
            }
        }
        return null;
    }
    
    public String ocuparMesa(int id, String pedido) {
        for (Mesa mesa : mesas) {
            if (mesa.getId() == id && mesa.getEstado().equals("LIBRE")) {
                mesa.setEstado("OCUPADA");
                mesa.setPedidoActual(pedido);
                return "Mesa ocupada exitosamente";
            }
        }
        return "No se puede ocupar la mesa";
    }
    
    // Sistema Delivery
    public List<PedidoDelivery> obtenerDeliveries() { 
        return deliveries; 
    }
    
    public PedidoDelivery crearPedidoDelivery(PedidoDelivery pedido) {
        pedido.setId(idCounter.getAndIncrement());
        pedido.setEstado("PENDIENTE");
        deliveries.add(pedido);
        return pedido;
    }
    
    public PedidoDelivery actualizarEstadoDelivery(int id, String estado) {
        for (PedidoDelivery pedido : deliveries) {
            if (pedido.getId() == id) {
                pedido.setEstado(estado);
                return pedido;
            }
        }
        return null;
    }
    
    // Sistema Insumos
    public List<Insumo> obtenerInsumos() { 
        return insumos; 
    }
    
    public Insumo actualizarStock(int id, int cantidad, String operacion) {
        for (Insumo insumo : insumos) {
            if (insumo.getId() == id) {
                if (operacion.equals("AGREGAR")) {
                    insumo.setCantidad(insumo.getCantidad() + cantidad);
                    return insumo;
                } else if (operacion.equals("USAR")) {
                    if (insumo.getCantidad() >= cantidad) {
                        insumo.setCantidad(insumo.getCantidad() - cantidad);
                        return insumo;
                    } else {
                        return null; // Stock insuficiente
                    }
                }
            }
        }
        return null;
    }
    
    public List<Insumo> verificarStockBajo() {
        List<Insumo> bajos = new ArrayList<>();
        for (Insumo insumo : insumos) {
            if (insumo.getCantidad() < insumo.getStockMinimo()) {
                bajos.add(insumo);
            }
        }
        return bajos;
    }
    
    // Sistema Facturas
    public Factura generarFactura(String cliente, double total, String detalles, String tipo) {
        Factura factura = new Factura();
        factura.setId(idCounter.getAndIncrement());
        factura.setCliente(cliente);
        factura.setFecha(new Date());
        factura.setTotal(total);
        factura.setDetalles(detalles);
        factura.setTipo(tipo);
        facturas.add(factura);
        return factura;
    }
    
    public List<Factura> obtenerFacturas() { 
        return facturas; 
    }
    
    // Sistema Reportes
    public Map<String, Object> generarReporteGeneral() {
        Map<String, Object> reporte = new HashMap<>();
        
        // Estadísticas de mesas
        long mesasOcupadas = mesas.stream().filter(m -> m.getEstado().equals("OCUPADA")).count();
        long mesasLibres = mesas.stream().filter(m -> m.getEstado().equals("LIBRE")).count();
        long mesasReservadas = mesas.stream().filter(m -> m.getEstado().equals("RESERVADA")).count();
        
        // Estadísticas de deliveries
        long deliveriesPendientes = deliveries.stream().filter(d -> d.getEstado().equals("PENDIENTE")).count();
        long deliveriesPreparacion = deliveries.stream().filter(d -> d.getEstado().equals("EN_PREPARACION")).count();
        long deliveriesCamino = deliveries.stream().filter(d -> d.getEstado().equals("EN_CAMINO")).count();
        long entregados = deliveries.stream().filter(d -> d.getEstado().equals("ENTREGADO")).count();
        
        // Ingresos totales
        double ingresosTotales = facturas.stream().mapToDouble(Factura::getTotal).sum();
        
        // Insumos bajos
        List<Insumo> insumosBajos = verificarStockBajo();
        
        reporte.put("mesasOcupadas", mesasOcupadas);
        reporte.put("mesasLibres", mesasLibres);
        reporte.put("mesasReservadas", mesasReservadas);
        reporte.put("totalMesas", mesas.size());
        reporte.put("deliveriesPendientes", deliveriesPendientes);
        reporte.put("deliveriesPreparacion", deliveriesPreparacion);
        reporte.put("deliveriesCamino", deliveriesCamino);
        reporte.put("deliveriesEntregados", entregados);
        reporte.put("totalDeliveries", deliveries.size());
        reporte.put("ingresosTotales", ingresosTotales);
        reporte.put("totalFacturas", facturas.size());
        reporte.put("insumosBajos", insumosBajos);
        
        return reporte;
    }
}