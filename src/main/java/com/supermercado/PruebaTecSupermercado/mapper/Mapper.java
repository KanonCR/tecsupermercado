package com.supermercado.PruebaTecSupermercado.mapper;

import com.supermercado.PruebaTecSupermercado.dto.DetalleVentaDTO;
import com.supermercado.PruebaTecSupermercado.dto.ProductoDTO;
import com.supermercado.PruebaTecSupermercado.dto.SucursalDTO;
import com.supermercado.PruebaTecSupermercado.dto.VentaDTO;
import com.supermercado.PruebaTecSupermercado.model.Producto;
import com.supermercado.PruebaTecSupermercado.model.Sucursal;
import com.supermercado.PruebaTecSupermercado.model.Venta;

import java.util.stream.Collectors;

public class Mapper {
// el patron DTO busca que desliguemos la entidad de los datos y podamos devolver únicamente lo que se necesita

    //Mapeo de producto a ProductoDTO
    public static ProductoDTO toDTO(Producto p){
        if(p == null) return null;

        return ProductoDTO.builder() // patrón de diseño builder
                .id(p.getId())
                .nombre(p.getNombre())
                .categoria(p.getCategoria())
                .precio(p.getPrecio())
                .cantidad(p.getCantidad())
                .build();
    }

    //Mapeo de Venta a VentaDTo
    public static VentaDTO toDTO(Venta venta) {
        if (venta == null) return null;

        var detalle = venta.getDetalle().stream().map(det ->
                DetalleVentaDTO.builder()
                        .id(det.getProducto().getId())
                        .nombreProducto(det.getProducto().getNombre())
                        .cantidadProducto(det.getCantidadProducto())
                        .precio(det.getPrecio())
                        .subtotal(det.getPrecio() * det.getCantidadProducto())
                        .build()
        ).collect(Collectors.toList()); //Collector programación funcional, recolecta todos los valores

        var total = detalle.stream()
                .map(DetalleVentaDTO::getSubtotal)
                .reduce(0.0, Double::sum); // con décimal se usa distinto a reduce

        return VentaDTO.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .idSucursal(venta.getSucursal().getId())
                .estado(venta.getEstado())
                .detalle(detalle)
                .total(total)
                .build();
    }

    //Mapeo de Sucursal a SucursalDTO
    public static SucursalDTO toDTO(Sucursal s) {
        if (s == null) return null;
        return SucursalDTO.builder()
                .id(s.getId())
                .nombre(s.getNombre())
                .direccion(s.getDireccion())
                .build();
    }

}
