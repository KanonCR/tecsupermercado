package com.supermercado.PruebaTecSupermercado.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // estrategia de generación del ID ya sea incremental etc
    private Long id;
    private String nombre;
    private String categoria;
    private Double precio;
    private int cantidad;

}//
