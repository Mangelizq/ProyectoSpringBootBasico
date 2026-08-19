package com.ebac.modulo61.repository;

import com.ebac.modulo61.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
