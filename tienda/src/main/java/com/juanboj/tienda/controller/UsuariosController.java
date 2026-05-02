package com.juanboj.tienda.controller;

import com.juanboj.tienda.entity.Usuarios;
import com.juanboj.tienda.service.UsuariosService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.BindingResult;

@Controller
@RequestMapping("/usuarios")
public class UsuariosController {

    private final UsuariosService usuariosService;

    public UsuariosController(UsuariosService usuariosService) {
        this.usuariosService = usuariosService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuariosService.listar());
        return "usuarios";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuarios", new Usuarios());
        model.addAttribute("modoEdicion", false);
        return "usuarios-form";
    }

    @PostMapping("/guardar")
    public String crear(@Valid @ModelAttribute("usuarios") Usuarios usuarios, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("modoEdicion", false);
            return "usuarios-form";
        }
        usuariosService.crear(usuarios);
        return "redirect:/usuarios";
    }

    @GetMapping("/buscar")
    public String buscarPorId(@RequestParam(name = "codigoUsuario") Integer codigoUsuario, Model model) {
        try {
            Usuarios usuarios = usuariosService.buscarPorId(codigoUsuario);
            model.addAttribute("usuarioEncontrado", usuarios);
        } catch (Exception e) {
            model.addAttribute("error", "Usuario no encontrado");
            model.addAttribute("usuarios", usuariosService.listar());
        }
        return "usuarios";
    }

    @GetMapping("/editar/{codigoUsuario}")
    public String mostrarFormularioEditar(@PathVariable Integer codigoUsuario, Model model) {
        Usuarios usuarios = usuariosService.buscarPorId(codigoUsuario);
        model.addAttribute("usuarios", usuarios);
        model.addAttribute("modoEdicion", true);
        return "usuarios-form";
    }

    @PostMapping("/actualizar/{codigoUsuario}")
    public String actualizar(@PathVariable Integer codigoUsuario, @Valid @ModelAttribute("usuarios") Usuarios usuarios, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("modoEdicion", true);
            return "usuarios-form";
        }
        usuariosService.actualizar(usuarios, codigoUsuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/eliminar/{codigoUsuario}")
    public String eliminar(@PathVariable Integer codigoUsuario) {
        usuariosService.eliminar(codigoUsuario);
        return "redirect:/usuarios";
    }
}