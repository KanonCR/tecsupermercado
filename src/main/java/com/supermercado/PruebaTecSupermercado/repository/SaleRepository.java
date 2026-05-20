package com.supermercado.PruebaTecSupermercado.repository;

import com.supermercado.PruebaTecSupermercado.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository extends JpaRepository<Sale, Long> {
}
