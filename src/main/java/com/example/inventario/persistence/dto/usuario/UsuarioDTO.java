package com.example.inventario.persistence.dto.usuario;

import lombok.Data;

@Data
public class UsuarioDTO {
    private String auth0Id;
    private String nombre;
    private String email;
}
