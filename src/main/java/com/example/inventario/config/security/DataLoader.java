package com.example.inventario.config.security;

import com.example.inventario.persistence.entity.Producto;
import com.example.inventario.persistence.entity.Rol;
import com.example.inventario.persistence.enums.NombreRol;
import com.example.inventario.persistence.repository.ProductoRepository;
import com.example.inventario.persistence.repository.RolRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DataLoader implements CommandLineRunner {
    private final RolRepository rolRepo;
    private final ProductoRepository productoRepo;

    public DataLoader(RolRepository rolRepo, ProductoRepository productoRepo) {
        this.rolRepo = rolRepo;
        this.productoRepo = productoRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        if (rolRepo.count() == 0) {
            log.info("Cargo roles iniciales");
            Rol admin = new Rol();
            admin.setNombre(NombreRol.ROLE_ADMIN);
            rolRepo.save(admin);
            Rol user = new Rol();
            user.setNombre(NombreRol.ROLE_USER);
            rolRepo.save(user);
        }

        if (productoRepo.count() == 0) {
            log.info("Cargando productos de prueba...");
            Producto p = new Producto();
            p.setSku("LAPTOP-001");
            p.setNombre("MacBook Pro 14");
            p.setStockActual(0);
            p.setStockMinimo(5);
            p.setPrecio(1999.99);
            productoRepo.save(p);
        }
    }
}
