package com.supermercado.PruebaTecSupermercado.dto;



import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SaleDTO {
    //Datos de la venta
    private Long id;
    private LocalDate date; //LocalDate toma el formato port defecto
    private String status;
    //Datos de la sucursal
    private Long idBranch;
    //Lista de detalles
    private List<SaleDetailDTO> detail;

    //Total de la venta
    private Double total;

}//
