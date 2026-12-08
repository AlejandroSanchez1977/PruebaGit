package com.CDA.TP.Productos.controller;

import com.CDA.TP.Productos.dto.ProductoDto;
import com.CDA.TP.Productos.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/producto")
public class ProductoController {
    private final ProductoService service;
    public ProductoController(ProductoService service){
        this.service = service;
    }

    // Doy de alta Productos
    @PostMapping
    public ResponseEntity<Map<String, String>> AltaProducto(@Valid @RequestBody ProductoDto dto) {
        String resultado = service.AltaProducto(dto);
        if (resultado.startsWith("Error")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("mensaje", resultado));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", resultado));
    }

    //Consulta Productos
    @GetMapping("/{id}")
    public  ResponseEntity<?> ConsultarProducto(@PathVariable long id){
        ProductoDto dto =  service.ConsultarProducto(id);
        if (dto != null){
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensaje", "No se encontrado ninguna producto con el ID " + id));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> EliminarProducto(@PathVariable long id){
        String resultado = service.EliminarProducto(id);
        if (resultado.startsWith("Error")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("mensaje", resultado));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", resultado));
    }

    @GetMapping("/Buscar")
    public ResponseEntity<?> ConsultarDescripcion(@RequestParam String descripcio){
        List<ProductoDto> resultado = service.ConsultarDescripcion(descripcio);

        if (resultado.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensaje", "No se encontró el producto"));
        }
        return ResponseEntity.ok(resultado);
    }

    @PostMapping("/{id}/vender")
    public ResponseEntity<Map<String, String>> VenderProducto(@PathVariable long id, @RequestParam int cantidad){
        String resultado = service.VenderProducto(id, cantidad);
        if (resultado.startsWith("Error")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("mensaje", resultado));
        };
        return ResponseEntity.ok(Map.of("mensaje", resultado));
    }
}
