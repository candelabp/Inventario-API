package com.example.inventario.persistence.entity;

import com.example.inventario.persistence.enums.TipoMovimiento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
@Entity
public class Movimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name= "producto_id", nullable = false)
    private Producto producto;
    @Enumerated(EnumType.STRING)
    private TipoMovimiento tipo;
    @Column(nullable = false)
    private Integer cantidad;
    private LocalDateTime fecha =  LocalDateTime.now();
    private String observacion;
    @ManyToOne
    @JoinColumn(name="usuario_id", nullable = false)
    private Usuario usuario;
}
