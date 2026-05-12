package com.supermercado.PruebaTecSupermercado.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Getter @Setter
@NoArgsConstructor // agrega el constructor vacío
@AllArgsConstructor // agrega el constructor con parámetros
@Builder
@Entity
public class Sucursal {
    // se crea el mapeo del JPA
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // estrategia de generación del ID ya sea incremental etc
    private Long id;
    private String nombre;
    private String direccion;
}
