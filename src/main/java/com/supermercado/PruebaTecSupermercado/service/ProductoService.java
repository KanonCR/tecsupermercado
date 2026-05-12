package com.supermercado.PruebaTecSupermercado.service;

import com.supermercado.PruebaTecSupermercado.dto.ProductoDTO;
import com.supermercado.PruebaTecSupermercado.exception.NotFoundException;
import com.supermercado.PruebaTecSupermercado.mapper.Mapper;
import com.supermercado.PruebaTecSupermercado.model.Producto;
import com.supermercado.PruebaTecSupermercado.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
// Recordar que el service es un intermediario entre controller y repository
@Service
public class ProductoService implements IProductoService {
    //La anotación @Autowired en Spring Boot se usa para realizar inyección de dependencias automática.
    // sirve para evita crear objetos manualmente con new y permite que Spring administre las dependencias.
    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public List<ProductoDTO> traerProductos() {
        //findAll() traetodo
        // stream se usa para programación funcional
        // se crea una clase Mappers para indicarle como mapear
        return productoRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductoDTO crearProducto(ProductoDTO productoDto) {

        Producto prod = Producto.builder()
                .nombre(productoDto.getNombre())
                .categoria(productoDto.getCategoria())
                .precio(productoDto.getPrecio())
                .cantidad(productoDto.getCantidad())
                .build();
        return Mapper.toDTO(productoRepository.save(prod));
    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDto) {
        // Se busca que exista ese producto
        Producto prod = productoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        prod.setNombre(productoDto.getNombre());
        prod.setCategoria(productoDto.getCategoria());
        prod.setCantidad(productoDto.getCantidad());
        prod.setPrecio(productoDto.getPrecio());

        return Mapper.toDTO(productoRepository.save(prod));
    }

    @Override
    public void eliminarProducto(Long id) {

        if (!productoRepository.existsById(id)) {
            throw new NotFoundException("Producto no encontrado para eliminar");
        }
        productoRepository.deleteById(id);

    }
}
