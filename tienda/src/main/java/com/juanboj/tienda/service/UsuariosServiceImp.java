package com.juanboj.tienda.service;

import com.juanboj.tienda.entity.Usuarios;
import com.juanboj.tienda.repository.UsuariosRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class UsuariosServiceImp implements UsuariosService {

    private final UsuariosRepository usuariosRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuariosServiceImp(UsuariosRepository usuariosRepository, PasswordEncoder passwordEncoder) {
        this.usuariosRepository = usuariosRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<Usuarios> listar() {
        return usuariosRepository.findAll();
    }

    @Override
    @Transactional
    public Usuarios crear(Usuarios usuarios) {
        usuarios.setCodigoUsuario(null);
        usuarios.setPassword(passwordEncoder.encode(usuarios.getPassword()));
        return usuariosRepository.save(usuarios);
    }

    @Override
    @Transactional
    public Usuarios actualizar(Usuarios usuarios, Integer codigoUsuario) {
        Usuarios existe = buscarPorId(codigoUsuario);
        existe.setUsername(usuarios.getUsername());
        if (usuarios.getPassword() != null && !usuarios.getPassword().isEmpty()) {
            existe.setPassword(passwordEncoder.encode(usuarios.getPassword()));
        }
        existe.setEmail(usuarios.getEmail());
        existe.setRol(usuarios.getRol());
        existe.setEstado(usuarios.getEstado());
        return usuariosRepository.save(existe);
    }

    @Override
    public Usuarios buscarPorId(Integer codigoUsuario) {
        return usuariosRepository.findById(codigoUsuario).orElse(null);
    }

    @Override
    @Transactional
    public void eliminar(Integer codigoUsuario) {
        usuariosRepository.deleteById(codigoUsuario);
    }

    @Override
    @Transactional
    public Usuarios registrar(Usuarios usuario) {
        usuario.setCodigoUsuario(null);
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuario.setRol("USER");
        usuario.setEstado(true);
        return usuariosRepository.save(usuario);
    }
}