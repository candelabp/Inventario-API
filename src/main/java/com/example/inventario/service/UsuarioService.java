package com.example.inventario.service;

import com.example.inventario.persistence.entity.Usuario;
import com.example.inventario.persistence.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UsuarioService {
    private final UsuarioRepository usuarioRepo;

    public Usuario obtenerOSincronizar(Jwt jwt) {
        String auth0Id = jwt.getSubject();

        return usuarioRepo.findByAuth0Id(auth0Id)
                .orElseGet(() -> {
                    log.info("Primer ingreso del usuario {}, creando registro local...", auth0Id);
                    Usuario nuevoUsuario = new Usuario();
                    nuevoUsuario.setAuth0Id(auth0Id);
                    nuevoUsuario.setNombre(jwt.getClaimAsString("name"));
                    nuevoUsuario.setEmail(jwt.getClaimAsString("email"));
                    return usuarioRepo.save(nuevoUsuario);
                });
    }
}
