package com.supermercado.PruebaTecSupermercado.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Sale {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY) // estrategia de generación del ID ya sea incremental etc
   private Long id;
   private LocalDate date; //LocalDate toma el formato port defecto
   private String status;
   private Double total;
   @ManyToOne // muchas ventas van a estar asociadas a esta sucursal
   private Branch branch; // relación de venta con sucursal (una venta tiene una sucursal)

   // con la relación bidireccional  no hace falta crea el repository de DetalleVenta ya JPA lo hace
   @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL, orphanRemoval = true,
               fetch = FetchType.EAGER) //1 n de venta a detalle de venta, siempre en mappeBy va el nombre que esta en DetalleVenta
   private List<SaleDetail> detail = new ArrayList<>();


}//
