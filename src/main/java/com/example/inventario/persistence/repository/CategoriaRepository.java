package com.example.inventario.persistence.repository;

import com.example.inventario.persistence.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface CategoriaRepository  extends JpaRepository<Categoria, Long> {
}
