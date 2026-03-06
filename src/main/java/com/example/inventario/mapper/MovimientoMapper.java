package com.example.inventario.mapper;

import com.example.inventario.persistence.dto.movimiento.MovimientoDTO;
import com.example.inventario.persistence.dto.movimiento.MovimientoRequestDTO;
import com.example.inventario.persistence.entity.Movimiento;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MovimientoMapper {
    @Mapping(source = "producto.sku", target = "sku")
    @Mapping(source="producto.nombre", target = "nombreProducto")
    @Mapping(source = "usuario.nombre", target = "usuarioNombre")
    MovimientoDTO toDTO(Movimiento movimiento);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fecha", ignore = true)
    @Mapping(target = "producto", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    Movimiento toEntity(MovimientoRequestDTO requestDto);
    List<MovimientoDTO> toDTOList(List<Movimiento> movimientos);
}
