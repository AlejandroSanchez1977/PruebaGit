package com.CDA.Productos.Service;

import org.springframework.stereotype.Service;
import com.CDA.Productos.Models.ProductoModels;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {
    private final List<ProductoModels> tablaProductos = new ArrayList<>();
    private Long IDTabla = 1L;

    public ProductoModels guardar(ProductoModels producto) {
        producto.setId(IDTabla);
        IDTabla++;
        tablaProductos.add(producto);
        return producto;
    }
    public List<ProductoModels> obtenerTodos() {
        return new ArrayList<>(tablaProductos);
    }
}
