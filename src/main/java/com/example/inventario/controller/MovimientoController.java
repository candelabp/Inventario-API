package com.example.inventario.controller;

import com.example.inventario.persistence.dto.movimiento.MovimientoRequestDTO;
import com.example.inventario.service.MovimientoService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/movimientos")
@Slf4j
public class MovimientoController {
    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService){
        this.movimientoService = movimientoService;
    }
    @PostMapping
    public ResponseEntity<Void> registrar(
            @Valid @RequestBody MovimientoRequestDTO dto,
            @AuthenticationPrincipal Jwt jwt
            ){
        String auth0Id = jwt.getSubject();
        log.info("Registrando movimiento de tipo {} para el producto SKU: {} por el usuario: {}",
                dto.getTipo(), dto.getSku(), auth0Id);
        movimientoService.registrarMovimiento(dto, auth0Id);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
