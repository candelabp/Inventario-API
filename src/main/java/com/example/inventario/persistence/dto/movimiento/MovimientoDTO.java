package com.example.inventario.persistence.dto.movimiento;

import java.time.LocalDateTime;

public class MovimientoDTO {
    private Long id;
    private String sku;
    private String nombreProducto;
    private Integer cantidad;
    private String tipo;
    private LocalDateTime fecha;
    private String usuarioNombre;
    private String observacion;
}
