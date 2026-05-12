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
public class DetalleVenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // estrategia de generación del ID ya sea incremental etc
   private Long id;

   //Detalle Venta una venta tiene muchos detalles
   @ManyToOne (fetch = FetchType.LAZY)
   @JoinColumn(name= "ventaId") //para BD relación
   private Venta venta;

   //Detalle Producto
   @ManyToOne (fetch = FetchType.LAZY)
   @JoinColumn(name= "productoId") //para BD
   private Producto producto;
   private Integer cantidadProducto;
   private Double precio;

}//
