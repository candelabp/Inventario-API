package com.example.inventario.service;

import com.example.inventario.mapper.CategoriaMapper;
import com.example.inventario.persistence.repository.CategoriaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class CategoriaService {
private CategoriaRepository categoriaRepo;
private CategoriaMapper categoriaMapper;



}
