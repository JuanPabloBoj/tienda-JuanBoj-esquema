package com.juanboj.tienda.repository;

import com.juanboj.tienda.entity.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientesRepository extends JpaRepository<Clientes, Long> {
}
