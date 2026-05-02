package com.juanboj.tienda.controller;

import com.juanboj.tienda.entity.Productos;
import com.juanboj.tienda.service.ProductosService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductosController {

    private final ProductosService productosService;

    public ProductosController(ProductosService productosService) {
        this.productosService = productosService;
    }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("productos", productosService.listar());
        return "productos";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model){
        model.addAttribute("productos", new Productos());
        model.addAttribute("modoEdicion", false);
        return "productos-form";
    }

    @PostMapping("/guardar")
    public String crear(@Valid @ModelAttribute("productos") Productos productos, BindingResult result, Model model){
        if (result.hasErrors()){
            model.addAttribute("modoEdicion", false);
            return "productos-form";
        }
        productosService.crear(productos);
        return "redirect:/productos";
    }

    @GetMapping("/buscar")
    public String buscarPorId(@RequestParam(name = "codigoProducto") @Min(value = 1) Integer codigoProducto, Model model){
        try {
            Productos productos = productosService.buscarPorId(codigoProducto);
            model.addAttribute("productoEncontrado", productos);
        } catch (Exception e) {
            model.addAttribute("error", "Producto no encontrado");
            model.addAttribute("productos", productosService.listar());
        }
        return "productos";
    }

    @GetMapping("/editar/{codigoProducto}")
    public String mostrarFormularioEditar(@PathVariable Integer codigoProducto, Model model){
        Productos productos = productosService.buscarPorId(codigoProducto);
        model.addAttribute("productos", productos);
        model.addAttribute("modoEdicion", true);
        return "productos-form";
    }

    @PostMapping("/actualizar/{codigoProducto}")
    public String actualizar(@PathVariable Integer codigoProducto, @Valid @ModelAttribute("productos") Productos productos, BindingResult result, Model model){
        if(result.hasErrors()){
            model.addAttribute("modoEdicion", true);
            return "productos-form";
        }
        productosService.actualizar(productos, codigoProducto);
        return "redirect:/productos";
    }

    @GetMapping("/eliminar/{codigoProducto}")
    public String eliminar(@PathVariable Integer codigoProducto){
        productosService.eliminar(codigoProducto);
        return "redirect:/productos";
    }
}