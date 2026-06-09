package com.restaurant.controller;

import com.restaurant.model.*;
import com.restaurant.service.RestaurantService;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;

@Controller
public class RestaurantController {
    
    @Autowired
    private RestaurantService service;
    
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("mesas", service.obtenerMesas());
        model.addAttribute("insumos", service.obtenerInsumos());
        model.addAttribute("deliveries", service.obtenerDeliveries());
        model.addAttribute("facturas", service.obtenerFacturas());
        model.addAttribute("reporte", service.generarReporteGeneral());
        return "dashboard";
    }
    
    @PostMapping("/mesa/ocupar")
    public String ocuparMesa(@RequestParam int id, @RequestParam String pedido) {
        service.ocuparMesa(id, pedido);
        return "redirect:/";
    }
    
    @PostMapping("/mesa/liberar")
    public String liberarMesa(@RequestParam int id) {
        service.cambiarEstadoMesa(id, "LIBRE");
        return "redirect:/";
    }
    
    @PostMapping("/delivery/nuevo")
    public String nuevoDelivery(@ModelAttribute PedidoDelivery pedido) {
        service.crearPedidoDelivery(pedido);
        return "redirect:/";
    }
    
    @PostMapping("/delivery/estado")
    public String actualizarDelivery(@RequestParam int id, @RequestParam String estado) {
        service.actualizarEstadoDelivery(id, estado);
        return "redirect:/";
    }
    
    @PostMapping("/insumo/actualizar")
    public String actualizarInsumo(@RequestParam int id, @RequestParam int cantidad, @RequestParam String operacion) {
        service.actualizarStock(id, cantidad, operacion);
        return "redirect:/";
    }
    
    @PostMapping("/factura/generar")
    public String generarFactura(@RequestParam String cliente, @RequestParam double total, 
                                 @RequestParam String detalles, @RequestParam String tipo) {
        service.generarFactura(cliente, total, detalles, tipo);
        return "redirect:/";
    }
    
    @GetMapping("/factura/pdf/{id}")
    public void descargarFacturaPDF(@PathVariable int id, HttpServletResponse response) throws Exception {
        Factura factura = service.obtenerFacturas().stream()
            .filter(f -> f.getId() == id).findFirst().orElse(null);
        
        if (factura != null) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            Document document = new Document();
            PdfWriter.getInstance(document, baos);
            document.open();
            
            // Título
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph title = new Paragraph("RESTAURANTE LOGISTICS", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            
            document.add(new Paragraph(" "));
            document.add(new Paragraph("FACTURA #" + factura.getId(), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14)));
            document.add(new Paragraph(" "));
            
            // Información de la factura
            document.add(new Paragraph("Cliente: " + factura.getCliente()));
            document.add(new Paragraph("Fecha: " + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(factura.getFecha())));
            document.add(new Paragraph("Tipo: " + factura.getTipo()));
            document.add(new Paragraph("Detalles: " + factura.getDetalles()));
            document.add(new Paragraph(" "));
            
            // Total
            Font totalFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);
            Paragraph total = new Paragraph("TOTAL: $" + String.format("%.2f", factura.getTotal()), totalFont);
            total.setAlignment(Element.ALIGN_RIGHT);
            document.add(total);
            
            document.add(new Paragraph(" "));
            document.add(new Paragraph("¡Gracias por su preferencia!", FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 10)));
            
            document.close();
            
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=factura_" + factura.getId() + ".pdf");
            response.getOutputStream().write(baos.toByteArray());
        }
    }
}