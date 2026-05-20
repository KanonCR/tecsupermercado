package com.supermercado.PruebaTecSupermercado.service;

import com.supermercado.PruebaTecSupermercado.dto.ProductDTO;
import com.supermercado.PruebaTecSupermercado.exception.NotFoundException;
import com.supermercado.PruebaTecSupermercado.mapper.Mapper;
import com.supermercado.PruebaTecSupermercado.model.Product;
import com.supermercado.PruebaTecSupermercado.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
// Recordar que el service es un intermediario entre controller y repository
@Service
public class ProductService implements IProductService {
    //La anotación @Autowired en Spring Boot se usa para realizar inyección de dependencias automática.
    // sirve para evita crear objetos manualmente con new y permite que Spring administre las dependencias.
    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<ProductDTO> obtainProducts() {
        //findAll() traetodo
        // stream se usa para programación funcional
        // se crea una clase Mappers para indicarle como mapear
        return productRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductDTO createProduct(ProductDTO productDto) {

        Product prod = Product.builder()
                .name(productDto.getName())
                .category(productDto.getCategory())
                .price(productDto.getPrice())
                .quantity(productDto.getQuantity())
                .build();
        return Mapper.toDTO(productRepository.save(prod));
    }

    @Override
    public ProductDTO updateProduct(Long id, ProductDTO productDto) {
        // Se busca que exista ese producto
        Product prod = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        prod.setName(productDto.getName());
        prod.setCategory(productDto.getCategory());
        prod.setQuantity(productDto.getQuantity());
        prod.setPrice(productDto.getPrice());

        return Mapper.toDTO(productRepository.save(prod));
    }

    @Override
    public void removeProduct(Long id) {

        if (!productRepository.existsById(id)) {
            throw new NotFoundException("Producto no encontrado para eliminar");
        }
        productRepository.deleteById(id);

    }
}
