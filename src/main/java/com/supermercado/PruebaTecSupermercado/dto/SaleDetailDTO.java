package com.supermercado.PruebaTecSupermercado.dto;

import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SaleDetailDTO {

    private Long id;
    //Detalle
    private String productName;
    private Integer productQuantity;
    private Double price;
    //campo calculado
    private Double subtotal;

}//
