package com.juanboj.tienda.controller;

import com.juanboj.tienda.entity.Ventas;
import com.juanboj.tienda.service.VentasService;
import com.juanboj.tienda.service.ClientesService;
import com.juanboj.tienda.service.UsuariosService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ventas")
public class VentasController {

    private final VentasService ventasService;
    private final ClientesService clientesService;
    private final UsuariosService usuariosService;

    public VentasController(VentasService ventasService, ClientesService clientesService, UsuariosService usuariosService) {
        this.ventasService = ventasService;
        this.clientesService = clientesService;
        this.usuariosService = usuariosService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("ventas", ventasService.listar());
        return "ventas";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("ventas", new Ventas());
        model.addAttribute("listaClientes", clientesService.listar());
        model.addAttribute("listaUsuarios", usuariosService.listar());
        model.addAttribute("modoEdicion", false);
        return "ventas-form";
    }

    @PostMapping("/guardar")
    public String crear(@Valid @ModelAttribute("ventas") Ventas ventas, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("listaClientes", clientesService.listar());
            model.addAttribute("listaUsuarios", usuariosService.listar());
            model.addAttribute("modoEdicion", false);
            return "ventas-form";
        }
        ventasService.crear(ventas);
        return "redirect:/ventas";
    }

    @GetMapping("/buscar")
    public String buscarPorId(@RequestParam(name = "codigoVenta") @Min(value = 1) Integer codigoVenta, Model model) {
        try {
            Ventas ventas = ventasService.buscarPorId(codigoVenta);
            model.addAttribute("ventaEncontrado", ventas);
        } catch (Exception e) {
            model.addAttribute("error", "Venta no encontrada");
            model.addAttribute("ventas", ventasService.listar());
        }
        return "ventas";
    }

    @GetMapping("/editar/{codigoVenta}")
    public String mostrarFormularioEditar(@PathVariable Integer codigoVenta, Model model) {
        Ventas ventas = ventasService.buscarPorId(codigoVenta);
        model.addAttribute("ventas", ventas);
        model.addAttribute("listaClientes", clientesService.listar());
        model.addAttribute("listaUsuarios", usuariosService.listar());
        model.addAttribute("modoEdicion", true);
        return "ventas-form";
    }

    @PostMapping("/actualizar/{codigoVenta}")
    public String actualizar(@PathVariable Integer codigoVenta, @Valid @ModelAttribute("ventas") Ventas ventas, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("listaClientes", clientesService.listar());
            model.addAttribute("listaUsuarios", usuariosService.listar());
            model.addAttribute("modoEdicion", true);
            return "ventas-form";
        }
        ventasService.actualizar(ventas, codigoVenta);
        return "redirect:/ventas";
    }

    @GetMapping("/eliminar/{codigoVenta}")
    public String eliminar(@PathVariable Integer codigoVenta) {
        ventasService.eliminar(codigoVenta);
        return "redirect:/ventas";
    }
}