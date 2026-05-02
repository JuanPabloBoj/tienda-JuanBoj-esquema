package com.juanboj.tienda.controller;

import com.juanboj.tienda.entity.Usuarios;
import com.juanboj.tienda.service.UsuariosService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UsuariosService usuariosService;

    public AuthController(UsuariosService usuariosService) {
        this.usuariosService = usuariosService;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new Usuarios());
        return "register";
    }

    @PostMapping("/register/save")
    public String registrarUsuario(@Valid @ModelAttribute("usuario") Usuarios usuario, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "register";
        }
        try {
            usuariosService.registrar(usuario);
            return "redirect:/login?success";
        } catch (Exception e) {
            model.addAttribute("error", "Error: " + e.getMessage());
            return "register";
        }
    }

    @GetMapping("/acceso-denegado")
    public String accesoDenegado() {
        return "acceso-denegado";
    }
}