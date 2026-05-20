package com.supermercado.PruebaTecSupermercado.mapper;

import com.supermercado.PruebaTecSupermercado.dto.SaleDetailDTO;
import com.supermercado.PruebaTecSupermercado.dto.ProductDTO;
import com.supermercado.PruebaTecSupermercado.dto.BranchDTO;
import com.supermercado.PruebaTecSupermercado.dto.SaleDTO;
import com.supermercado.PruebaTecSupermercado.model.Product;
import com.supermercado.PruebaTecSupermercado.model.Branch;
import com.supermercado.PruebaTecSupermercado.model.Sale;

import java.util.stream.Collectors;

public class Mapper {
// el patron DTO busca que desliguemos la entidad de los datos y podamos devolver únicamente lo que se necesita

    //Mapeo de producto a ProductoDTO
    public static ProductDTO toDTO(Product p){
        if(p == null) return null;

        return ProductDTO.builder() // patrón de diseño builder
                .id(p.getId())
                .name(p.getName())
                .category(p.getCategory())
                .price(p.getPrice())
                .quantity(p.getQuantity())
                .build();
    }

    //Mapeo de Venta a VentaDTo
    public static SaleDTO toDTO(Sale sale) {
        if (sale == null) return null;

        var detalle = sale.getDetail().stream().map(det ->
                SaleDetailDTO.builder()
                        .id(det.getProduct().getId())
                        .productName(det.getProduct().getName())
                        .productQuantity(det.getProductQuantity())
                        .price(det.getPrice())
                        .subtotal(det.getPrice() * det.getProductQuantity())
                        .build()
        ).collect(Collectors.toList()); //Collector programación funcional, recolecta todos los valores

        var total = detalle.stream()
                .map(SaleDetailDTO::getSubtotal)
                .reduce(0.0, Double::sum); // con décimal se usa distinto a reduce

        return SaleDTO.builder()
                .id(sale.getId())
                .date(sale.getDate())
                .idBranch(sale.getBranch().getId())
                .status(sale.getStatus())
                .detail(detalle)
                .total(total)
                .build();
    }

    //Mapeo de Sucursal a SucursalDTO
    public static BranchDTO toDTO(Branch s) {
        if (s == null) return null;
        return BranchDTO.builder()
                .id(s.getId())
                .name(s.getName())
                .address(s.getAddress())
                .build();
    }

}
