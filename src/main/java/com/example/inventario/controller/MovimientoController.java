package com.example.inventario.controller;

import com.example.inventario.persistence.dto.movimiento.MovimientoDTO;
import com.example.inventario.persistence.dto.movimiento.MovimientoRequestDTO;
import com.example.inventario.service.MovimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
@Slf4j
@RequiredArgsConstructor
public class MovimientoController {

    private final MovimientoService movimientoService;

    @PostMapping
    public ResponseEntity<MovimientoDTO> registrar(
            @Valid @RequestBody MovimientoRequestDTO dto,
            @AuthenticationPrincipal Jwt jwt
    ) {
        String auth0Id = jwt.getSubject();

        log.info("Registrando movimiento de tipo {} para el producto SKU: {} por el usuario: {}",
                dto.getTipo(), dto.getSku(), auth0Id);

        MovimientoDTO nuevoMovimiento = movimientoService.registrarMovimiento(dto, jwt);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoMovimiento);
    }
    @GetMapping("producto/{sku}")
    public ResponseEntity<List<MovimientoDTO>> obtenerHistorialPorProducto(@PathVariable String sku){
        log.info("Obteniendo historial de movimientos para el producto con SKU: {}", sku);
        List<MovimientoDTO> historial = movimientoService.obtenerHistorialPorProudcto(sku);
        return ResponseEntity.ok(historial);
    }
    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestParam Long id, @AuthenticationPrincipal Jwt jwt){
        String auth0Id = jwt.getSubject();
        log.info("Eliminando movimiento con ID: {} por el usuario: {}", id, auth0Id);
        movimientoService.delete(id, auth0Id);
        return ResponseEntity.noContent().build();
    }
}
