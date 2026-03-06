package com.example.inventario.controller;

import com.example.inventario.persistence.dto.usuario.UsuarioDTO;
import com.example.inventario.persistence.entity.Usuario;
import com.example.inventario.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService usuarioService;

    @GetMapping("/me")
    public ResponseEntity<UsuarioDTO> obtenerMiPerfil(@AuthenticationPrincipal Jwt jwt) {
        Usuario usuario = usuarioService.obtenerOSincronizar(jwt);

        // Mapeo manual simple o puedes usar tu UsuarioMapper
        UsuarioDTO dto = new UsuarioDTO();
        dto.setAuth0Id(usuario.getAuth0Id());
        dto.setNombre(usuario.getNombre());
        dto.setEmail(usuario.getEmail());

        return ResponseEntity.ok(dto);
    }
}
