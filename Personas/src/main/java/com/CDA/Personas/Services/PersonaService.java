package com.CDA.Personas.Services;

import com.CDA.Personas.DTO.PersonaDTO;
import com.CDA.Personas.Models.Persona;
import com.CDA.Personas.Repositories.PersonaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PersonaService {

    private final PersonaRepository repository;

    public PersonaService(PersonaRepository repository) {
        this.repository = repository;
    }

    public String darDeAlta(PersonaDTO dto) {
        if (dto.getDni() == null || dto.getDni().trim().isEmpty()) {
            return "Error: El DNI es obligatorio.";
        }
        if (repository.existsById(dto.getDni())) {
            return "Error: Ya existe una persona registrada con el DNI " + dto.getDni();
        }

        Persona persona = new Persona(
                dto.getDni(),
                dto.getNombres(),
                dto.getApellido(),
                dto.getFechaNacimiento(),
                dto.getEdad()
        );

        repository.save(persona);
        return "¡Persona registrada con éxito!";
    }

    public PersonaDTO consultarPorDni(String dni) {
        Optional<Persona> personaOpt = repository.findById(dni);
        if (personaOpt.isEmpty()) {
            return null;
        }
        Persona p = personaOpt.get();
        return new PersonaDTO(
                p.getDni(),
                p.getNombres(),
                p.getApellido(),
                p.getFechaNacimiento(),
                p.getEdad()
        );
    }

    public String darDeBaja(String dni) {
        if (!repository.existsById(dni)) {
            return "Error: No existe ninguna persona con el DNI " + dni;
        }
        repository.deleteById(dni);
        return "Persona eliminada correctamente.";
    }
}