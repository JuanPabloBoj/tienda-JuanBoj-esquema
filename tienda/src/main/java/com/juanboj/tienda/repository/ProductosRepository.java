package com.juanboj.tienda.repository;

import com.juanboj.tienda.entity.Productos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductosRepository extends JpaRepository<Productos, Integer> {
}
