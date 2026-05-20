package com.supermercado.PruebaTecSupermercado.service;

import com.supermercado.PruebaTecSupermercado.dto.SaleDTO;

import java.util.List;

public interface ISaleService {

    List<SaleDTO> obtainSales();
    SaleDTO createSale(SaleDTO saleDto);
    SaleDTO updateSale(Long id, SaleDTO saleDto);
    void removeSale(Long id);

}
