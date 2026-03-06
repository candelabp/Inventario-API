package com.example.inventario.service;

import com.example.inventario.exception.BusinessConflictException;
import com.example.inventario.exception.ResourceNotFoundException;
import com.example.inventario.mapper.ProductoMapper;
import com.example.inventario.persistence.dto.producto.ProductoDTO;
import com.example.inventario.persistence.dto.producto.ProductoRequestDTO;
import com.example.inventario.persistence.entity.Producto;
import com.example.inventario.persistence.repository.ProductoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class ProductoService {
    private final ProductoRepository productoRepo;
    private final ProductoMapper productoMapper;

    public List<ProductoDTO> listarTodos() {
        return productoMapper.toDTOList(productoRepo.findAll());
    }

    public ProductoDTO crear(ProductoRequestDTO dto) {
        if (productoRepo.existsBySku(dto.getSku())) {
            throw new BusinessConflictException("El SKU " + dto.getSku() + " ya existe.");
        }
        Producto nuevo = productoMapper.toEntity(dto);
        return productoMapper.toDTO(productoRepo.save(nuevo));
    }
    @Transactional
    public ProductoDTO actualizar(Long id, ProductoRequestDTO dto) {
        Producto productoExistente = productoRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con ID: " + id));

        if (!productoExistente.getSku().equals(dto.getSku()) && productoRepo.existsBySku(dto.getSku())) {
            throw new BusinessConflictException("El SKU " + dto.getSku() + " ya está en uso por otro producto.");
        }

        productoExistente.setNombre(dto.getNombre());
        productoExistente.setSku(dto.getSku());
        productoExistente.setDescripcion(dto.getDescripcion());
        productoExistente.setPrecio(dto.getPrecio());
        productoExistente.setStockMinimo(dto.getStockMinimo());

        Producto actualizado = productoRepo.save(productoExistente);
        return productoMapper.toDTO(actualizado);
    }
    @Transactional
    public void delete(Long id){
        Producto producto = productoRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Producto no encontrado con ID: " + id));
        producto.setActivo(false);
        productoRepo.save(producto);
        log.info("Producto con Id {} marcado como inactivo", id);

    }
}
