package com.CDA.TP.Productos.service;

import com.CDA.TP.Productos.Model.Producto;
import com.CDA.TP.Productos.Repository.ProductoRepository;
import com.CDA.TP.Productos.dto.ProductoDto;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {
    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {

        this.repository = repository;
    }

    public String AltaProducto(ProductoDto dto) {
        Producto producto = new Producto(
                null,
                dto.getNombre(),
                dto.getDescripcion(),
                dto.getPrecio(),
                dto.getStock()
        );
        repository.save(producto);
        return "Producto dado de Alta";
    }

    public ProductoDto ConsultarProducto(long id){
        Optional<Producto> producto = repository.findById(id);
        if(producto.isEmpty()){
            return null;
        }
        Producto p = producto.get();
        return new ProductoDto(
                p.getId(),
                p.getNombre(),
                p.getDescripcion(),
                p.getPrecio(),
                p.getStock()
        );
    }

    public String EliminarProducto(long id){
        Optional<Producto> producto = repository.findById(id);
        if(producto.isEmpty()){
            return "Error, no se encontró el producto";
        }
        repository.deleteById(id);
        return "Producto dado de baja";
    }

    public List<ProductoDto> ConsultarDescripcion(String descripcion) {
        List<Producto> productos = repository.findByDescripcionContainingIgnoreCase(descripcion);

        return productos.stream()
                .map(p -> new ProductoDto(
                        p.getId(),
                        p.getNombre(),
                        p.getDescripcion(),
                        p.getPrecio(),
                        p.getStock()
                ))
                .toList();
    }

    @Transactional
    public String VenderProducto(Long id, int cantidad) {
        if (cantidad <= 0){
            return "Error, la Cantidad no puede ser Cero";
        }
        Optional<Producto> producto = repository.findById(id);
        if (producto.isEmpty()){
            return "Error, El Producto on fue encontrado";
        }
        Producto p = producto.get();
        p.setStock(p.getStock() - cantidad);
        repository.save(p);
        return "Producto Vendido";
    }
}
