package com.supermercado.PruebaTecSupermercado.dto;

import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetalleVentaDTO {

    private Long id;
    //Detalle
    private String nombreProducto;
    private Integer cantidadProducto;
    private Double precio;
    //campo calculado
    private Double subtotal;

}//
