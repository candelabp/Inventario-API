package com.example.inventario.mapper;

import com.example.inventario.persistence.dto.producto.ProductoDTO;
import com.example.inventario.persistence.dto.producto.ProductoRequestDTO;
import com.example.inventario.persistence.entity.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductoMapper {
    ProductoDTO toDTO(Producto producto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "stockActual", constant = "0") // Los productos nuevos empiezan en 0
    Producto toEntity(ProductoRequestDTO dto);

    List<ProductoDTO> toDTOList(List<Producto> productos);

}
