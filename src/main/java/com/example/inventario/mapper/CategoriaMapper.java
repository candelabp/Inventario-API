package com.example.inventario.mapper;

import com.example.inventario.persistence.dto.categoria.CategoriaDTO;
import com.example.inventario.persistence.entity.Categoria;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {
    CategoriaDTO toDTO(Object categoria);
    Categoria toEntity(CategoriaDTO categoriaDTO);
}
