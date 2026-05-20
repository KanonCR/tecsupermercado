package com.supermercado.PruebaTecSupermercado.controller;

import com.supermercado.PruebaTecSupermercado.dto.SaleDTO;
import com.supermercado.PruebaTecSupermercado.service.ISaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class SaleController {

    @Autowired
    private ISaleService ventaService;

    @GetMapping
    public ResponseEntity<List<SaleDTO>> traerVentas() {
        return ResponseEntity.ok(ventaService.obtainSales());
    }

    /**
     * Crea una venta usando directamente VentaDTO en la request (opción simple, sin request separado).
     * Se espera que el DTO traiga la información
     *
     */
    @PostMapping
    public ResponseEntity<SaleDTO> create(@RequestBody SaleDTO dto) {
        SaleDTO created = ventaService.createSale(dto);
        return ResponseEntity.created(URI.create("/api/ventas/" + created.getId()))
                .body(created);
    }

    @PutMapping("/{id}")
    public SaleDTO actualizar(@PathVariable Long id, @RequestBody SaleDTO dto) {
        // Actualiza fecha, estado, idSucursal, total y reemplaza el detalle(datos del DTO)

        return ventaService.updateSale(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ventaService.removeSale(id);
        return ResponseEntity.noContent().build();
    }

}//
