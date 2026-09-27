package com.CDA.Productos.Controller;
import com.CDA.Productos.Models.ProductoModels;
import com.CDA.Productos.Service.ProductoService;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/productos")

public class ProductoController {
    private ProductoService productoservice;

    public ProductoController(ProductoService productoservice) {
        this.productoservice = productoservice;
    }

    // Realizo el Maping para que bruno identifique este punto para guardar Productos
    @PostMapping
    public ResponseEntity<ProductoModels> guardarProducto(@RequestBody ProductoModels producto) {
        ProductoModels nuevoProducto = productoservice.guardar(producto);
        return new ResponseEntity<>(nuevoProducto, HttpStatus.CREATED);
    }
    // Realizo el Maping con la variabe ID para que bruno pueda obtener informacion
    @GetMapping("/{id}")
    public ResponseEntity<List<ProductoModels>> obtenerTodos() {
        List<ProductoModels> lista = productoservice.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);
    }
}
