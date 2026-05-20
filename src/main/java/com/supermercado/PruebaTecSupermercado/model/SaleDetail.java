package com.supermercado.PruebaTecSupermercado.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class SaleDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // estrategia de generación del ID ya sea incremental etc
   private Long id;

   //Detalle Venta una venta tiene muchos detalles
   @ManyToOne (fetch = FetchType.LAZY)
   @JoinColumn(name= "saleId") //para BD relación
   private Sale sale;

   //Detalle Producto
   @ManyToOne (fetch = FetchType.LAZY)
   @JoinColumn(name= "productId") //para BD
   private Product product;
   private Integer productQuantity;
   private Double price;

}//
