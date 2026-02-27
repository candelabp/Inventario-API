package com.example.inventario.service;

import com.example.inventario.exception.InsufficientStockException;
import com.example.inventario.exception.ResourceNotFoundException;
import com.example.inventario.persistence.dto.movimiento.MovimientoRequestDTO;
import com.example.inventario.persistence.entity.Movimiento;
import com.example.inventario.persistence.entity.Producto;
import com.example.inventario.persistence.entity.Usuario;
import com.example.inventario.persistence.enums.TipoMovimiento;
import com.example.inventario.persistence.repository.MovimientoRepository;
import com.example.inventario.persistence.repository.ProductoRepository;
import com.example.inventario.persistence.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static com.example.inventario.persistence.enums.TipoMovimiento.*;

@Service
public class MovimientoService {
    @Autowired
    private ProductoRepository productoRepo;
    @Autowired
    private MovimientoRepository movimientoRepo;
    @Autowired
    private UsuarioRepository usuarioRepo;
    @Transactional
    public void registrarMovimiento(MovimientoRequestDTO dto, String auth0Id){
        Producto producto = productoRepo.findBySku(dto.getSku())
                .orElseThrow(()-> new ResourceNotFoundException("Producto con SKU" + dto.getSku() + " no encontrado"));
        Usuario usuario  =  usuarioRepo.findByAuth0Id(auth0Id)
                .orElseThrow(()-> new ResourceNotFoundException("Usuario no encontrado"));
        actualizarStock(producto, dto.getCantidad(), dto.getTipo());
        Movimiento movimiento = new Movimiento();
        movimiento.setProducto(producto);
        movimiento.setUsuario(usuario);
        movimiento.setCantidad(dto.getCantidad());
        movimiento.setTipo(dto.getTipo());
        movimiento.setObservacion(dto.getObservacion());
        movimiento.setFecha(LocalDateTime.now());

        movimientoRepo.save(movimiento);
        productoRepo.save(producto);


    }
    private void actualizarStock(Producto producto, Integer cantidad, TipoMovimiento tipo) {
        switch (tipo) {
            case ENTRADA ->
                    producto.setStockActual(producto.getStockActual() + cantidad);

            case SALIDA -> {
                if (producto.getStockActual() < cantidad) {
                    throw new InsufficientStockException("Stock insuficiente. Disponible: " + producto.getStockActual());
                }
                producto.setStockActual(producto.getStockActual() - cantidad);
            }

            case AJUSTE ->
                    producto.setStockActual(cantidad);
        }
    }

}
