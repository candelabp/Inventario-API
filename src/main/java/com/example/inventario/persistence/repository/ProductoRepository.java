package com.example.inventario.persistence.repository;

import com.example.inventario.persistence.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findBySku(String sku);
    boolean existsBySku(String sku);
    List<Producto> findAllByActivoTrue();
    Optional<Producto> findBySkuAndActivoTrue(String sku);

}
