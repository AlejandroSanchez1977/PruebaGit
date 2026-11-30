package com.CDA.Personas.Controller;

import com.CDA.Personas.DTO.PersonaDTO;
import com.CDA.Personas.Services.PersonaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/V1/personas")

public class PersonaController {

    private final PersonaService service;

    public PersonaController(PersonaService service) {
        this.service = service;
    }

    // POST http://localhost:8080/api/personas
    @PostMapping
    public ResponseEntity<Map<String, String>> darDeAlta(@Valid @RequestBody PersonaDTO dto) {
        String resultado = service.darDeAlta(dto);
        if (resultado.startsWith("Error")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("mensaje", resultado));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", resultado));
    }

    // GET http://localhost:8080/api/personas/{dni}
    @GetMapping("/{dni}")
    public ResponseEntity<?> consultarPorDni(@PathVariable String dni) {
        PersonaDTO dto = service.consultarPorDni(dni);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("mensaje", "No se encontró ninguna persona con el DNI " + dni));
    }

    // DELETE http://localhost:8080/api/personas/{dni}
    @DeleteMapping("/{dni}")
    public ResponseEntity<Map<String, String>> darDeBaja(@PathVariable String dni) {
        String resultado = service.darDeBaja(dni);
        if (resultado.startsWith("Error")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensaje", resultado));
        }
        return ResponseEntity.ok(Map.of("mensaje", resultado));
    }
}