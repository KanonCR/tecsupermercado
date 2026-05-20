package com.supermercado.PruebaTecSupermercado.service;

import com.supermercado.PruebaTecSupermercado.dto.ProductDTO;

import java.util.List;

public interface IProductService {

   List<ProductDTO> obtainProducts();
   ProductDTO createProduct(ProductDTO productDto);
   ProductDTO updateProduct(Long id, ProductDTO productDto);
   void removeProduct(Long id);

}//
