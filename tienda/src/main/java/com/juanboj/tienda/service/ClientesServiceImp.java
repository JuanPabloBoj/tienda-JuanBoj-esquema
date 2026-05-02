package com.juanboj.tienda.service;

import com.juanboj.tienda.entity.Clientes;
import com.juanboj.tienda.exception.ResourceNotFoundException;
import com.juanboj.tienda.repository.ClientesRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClientesServiceImp implements ClientesService {
    private final ClientesRepository clientesRepository;

    public ClientesServiceImp(ClientesRepository clientesRepository) {
        this.clientesRepository = clientesRepository;
    }

    @Override
    public List<Clientes> listar() {
        return clientesRepository.findAll();
    }

    @Override
    public Clientes crear(Clientes clientes) {
        return clientesRepository.save(clientes);
    }

    @Override
    public Clientes actualizar(Clientes clientes, Long dpi) {
        Clientes existe = buscarPorId(dpi);
        existe.setNombreCliente(clientes.getNombreCliente());
        existe.setApellidoCliente(clientes.getApellidoCliente());
        existe.setDireccion(clientes.getDireccion());
        existe.setEstado(clientes.getEstado());
        return clientesRepository.save(existe);
    }

    @Override
    public Clientes buscarPorId(Long dpi) {
        return clientesRepository.findById(dpi)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro al cliente con dpi: " + dpi));
    }

    @Override
    public void eliminar(Long dpi) {
        if (!clientesRepository.existsById(dpi)) {
            throw new ResourceNotFoundException("Cliente no encontrado con dpi: " + dpi);
        }
        clientesRepository.deleteById(dpi);
    }
}