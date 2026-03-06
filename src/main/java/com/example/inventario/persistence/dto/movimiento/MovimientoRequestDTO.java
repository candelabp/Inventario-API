package com.example.inventario.persistence.dto.movimiento;

import com.example.inventario.persistence.enums.TipoMovimiento;
import lombok.Data;

@Data
public class MovimientoRequestDTO {
    private String sku;
    private Integer cantidad;
    private TipoMovimiento tipo;
    private String observacion;

}
