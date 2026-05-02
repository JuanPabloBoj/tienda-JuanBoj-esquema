package com.juanboj.tienda.controller;

import com.juanboj.tienda.entity.Clientes;
import com.juanboj.tienda.service.ClientesService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
public class ClientesController {

    private final ClientesService clientesService;

    public ClientesController(ClientesService clientesService) {
        this.clientesService = clientesService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clientes", clientesService.listar());
        return "clientes";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("clientes", new Clientes());
        model.addAttribute("modoEdicion", false);
        return "clientes-form";
    }

    @PostMapping("/guardar")
    public String crear(@Valid @ModelAttribute("clientes") Clientes clientes, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("modoEdicion", false);
            return "clientes-form";
        }
        clientesService.crear(clientes);
        return "redirect:/clientes";
    }

    @GetMapping("/buscar")
    public String buscarPorId(@RequestParam(name = "dpiCliente") Long dpiCliente, Model model) {
        try {
            Clientes cliente = clientesService.buscarPorId(dpiCliente);
            model.addAttribute("clienteEncontrado", cliente);
        } catch (Exception e) {
            model.addAttribute("error", "Cliente no encontrado con el DPI proporcionado.");
            model.addAttribute("clientes", clientesService.listar());
        }
        return "clientes";
    }

    @GetMapping("/editar/{dpiCliente}")
    public String mostrarFormularioEditar(@PathVariable Long dpiCliente, Model model) {
        Clientes cliente = clientesService.buscarPorId(dpiCliente);
        model.addAttribute("clientes", cliente);
        model.addAttribute("modoEdicion", true);
        return "clientes-form";
    }

    @PostMapping("/actualizar/{dpiCliente}")
    public String actualizar(@PathVariable Long dpiCliente, @Valid @ModelAttribute("clientes") Clientes clientes, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("modoEdicion", true);
            return "clientes-form";
        }
        clientesService.actualizar(clientes, dpiCliente);
        return "redirect:/clientes";
    }

    @GetMapping("/eliminar/{dpiCliente}")
    public String eliminar(@PathVariable Long dpiCliente) {
        clientesService.eliminar(dpiCliente);
        return "redirect:/clientes";
    }
}