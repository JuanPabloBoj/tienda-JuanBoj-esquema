package com.juanboj.tienda.service;

import com.juanboj.tienda.entity.Clientes;
import java.util.List;

public interface ClientesService {
    List<Clientes> listar();
    Clientes crear(Clientes clientes);
    Clientes actualizar(Clientes clientes, Long dpi);
    Clientes buscarPorId(Long dpi);
    void eliminar(Long dpi);
}