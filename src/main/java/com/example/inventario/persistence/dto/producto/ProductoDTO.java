package com.example.inventario.persistence.dto.producto;

import lombok.Data;

@Data
public class ProductoDTO {
    private Long id;
    private String Sku;
    private String nombre;
    private double precio;
    private String descripcion;
    private Integer stockActual;
    private Integer stockMinimo;
    private String categoriaNombre;
}
