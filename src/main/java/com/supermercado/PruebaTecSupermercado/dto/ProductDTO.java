package com.supermercado.PruebaTecSupermercado.dto;

import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder // patrón de diseño Builder
public class ProductDTO {

    private Long id;
    private String name;
    private String category;
    private Double price;
    private int quantity;

}
