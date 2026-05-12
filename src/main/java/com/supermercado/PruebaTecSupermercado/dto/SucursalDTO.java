package com.supermercado.PruebaTecSupermercado.dto;

import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SucursalDTO {
    //Los DTO sirven para transferir datos es decir mostrar datos en particular
    private Long id;
    private String nombre;
    private String direccion;
}
