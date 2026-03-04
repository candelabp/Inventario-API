package com.example.inventario.service;

import com.example.inventario.exception.InsufficientStockException;
import com.example.inventario.exception.ResourceNotFoundException;
import com.example.inventario.mapper.MovimientoMapper;
import com.example.inventario.persistence.dto.movimiento.MovimientoDTO;
import com.example.inventario.persistence.dto.movimiento.MovimientoRequestDTO;
import com.example.inventario.persistence.entity.Movimiento;
import com.example.inventario.persistence.entity.Producto;
import com.example.inventario.persistence.entity.Usuario;
import com.example.inventario.persistence.enums.TipoMovimiento;
import com.example.inventario.persistence.repository.MovimientoRepository;
import com.example.inventario.persistence.repository.ProductoRepository;
import com.example.inventario.persistence.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static com.example.inventario.persistence.enums.TipoMovimiento.*;

@Service
@RequiredArgsConstructor
public class MovimientoService {

    private ProductoRepository productoRepo;
    private MovimientoRepository movimientoRepo;
    private UsuarioRepository usuarioRepo;
    private MovimientoMapper movimientoMapper;
    @Transactional
    public MovimientoDTO registrarMovimiento(MovimientoRequestDTO requestDTO, String auth0Id){
        Producto producto = productoRepo.findBySku(requestDTO.getSku())
                .orElseThrow(()-> new ResourceNotFoundException("Producto con SKU" + requestDTO.getSku() + " no encontrado"));
        Usuario usuario  =  usuarioRepo.findByAuth0Id(auth0Id)
                .orElseThrow(()-> new ResourceNotFoundException("Usuario no encontrado"));
        actualizarStock(producto, requestDTO.getCantidad(), requestDTO.getTipo());
        Movimiento movimiento = movimientoMapper.toEntity(requestDTO);
        movimiento.setProducto(producto);
        movimiento.setUsuario(usuario);
        movimiento.setFecha(LocalDateTime.now());

        Movimiento guardado = movimientoRepo.save(movimiento);
        return movimientoMapper.toDTO(guardado);


    }
    public List<MovimientoDTO> obtenerHistorialPorProudcto(String sku){
        if(!productoRepo.findBySku(sku).isPresent()){
            throw new ResourceNotFoundException("Producto con SKU" + sku + " no encontrado");
        }
        List<Movimiento> movimientos = movimientoRepo.findByProductoSkuOrderByFechaDesc(sku);
        return movimientoMapper.toDTOList(movimientos);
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
