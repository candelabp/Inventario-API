package com.example.inventario.persistence.dto.producto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductoRequestDTO {
    @NotBlank(message = "El SKU es obligatorio")
    private String sku;
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    private String descripcion;
    @Min(value = 0)
    private Integer stockMinimo;
    private Double precio;
}
