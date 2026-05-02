package com.juanboj.tienda.controller;

import com.juanboj.tienda.entity.DetallesVenta;
import com.juanboj.tienda.service.DetallesVentaService;
import com.juanboj.tienda.service.ProductosService;
import com.juanboj.tienda.service.VentasService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/detalles")
public class DetallesVentaController {

    private final DetallesVentaService detallesVentaService;
    private final ProductosService productosService;
    private final VentasService ventasService;

    public DetallesVentaController(DetallesVentaService detallesVentaService, ProductosService productosService, VentasService ventasService) {
        this.detallesVentaService = detallesVentaService;
        this.productosService = productosService;
        this.ventasService = ventasService;
    }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("detalles", detallesVentaService.listar());
        return "detallesVenta";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model){
        model.addAttribute("detalle", new DetallesVenta());
        model.addAttribute("listaProductos", productosService.listar());
        model.addAttribute("listaVentas", ventasService.listar());
        model.addAttribute("modoEdicion", false);
        return "detalle-form";
    }

    @PostMapping("/guardar")
    public String crear(@Valid @ModelAttribute("detalle") DetallesVenta detallesVenta, BindingResult result, Model model){
        if(result.hasErrors()){
            model.addAttribute("listaProductos", productosService.listar());
            model.addAttribute("listaVentas", ventasService.listar());
            model.addAttribute("modoEdicion", false);
            return "detalle-form";
        }
        detallesVentaService.crear(detallesVenta);
        return "redirect:/detalles";
    }

    @GetMapping("/buscar")
    public String buscarPorId(@RequestParam @Min(value = 1) Integer codigoDetalleVenta, Model model){
        try {
            DetallesVenta detallesVenta = detallesVentaService.buscarPorId(codigoDetalleVenta);
            model.addAttribute("detalleEncontrado", detallesVenta);
        } catch (Exception e) {
            model.addAttribute("error", "Detalle de venta no encontrado");
            model.addAttribute("detalles", detallesVentaService.listar());
        }
        return "detallesVenta";
    }

    @GetMapping("/editar/{codigoDetalleVenta}")
    public String mostrarFormularioEditar(@PathVariable Integer codigoDetalleVenta, Model model){
        DetallesVenta detallesVenta = detallesVentaService.buscarPorId(codigoDetalleVenta);
        model.addAttribute("detalle", detallesVenta);
        model.addAttribute("listaProductos", productosService.listar());
        model.addAttribute("listaVentas", ventasService.listar());
        model.addAttribute("modoEdicion", true);
        return "detalle-form";
    }

    @PostMapping("/actualizar/{codigoDetalleVenta}")
    public String actualizar(@PathVariable Integer codigoDetalleVenta, @Valid @ModelAttribute("detalle") DetallesVenta detallesVenta, BindingResult result, Model model){
        if (result.hasErrors()){
            model.addAttribute("listaProductos", productosService.listar());
            model.addAttribute("listaVentas", ventasService.listar());
            model.addAttribute("modoEdicion", true);
            return "detalle-form";
        }
        detallesVentaService.actualizar(detallesVenta, codigoDetalleVenta);
        return "redirect:/detalles";
    }

    @GetMapping("/eliminar/{codigoDetalleVenta}")
    public String eliminar(@PathVariable Integer codigoDetalleVenta){
        detallesVentaService.eliminar(codigoDetalleVenta);
        return "redirect:/detalles";
    }
}