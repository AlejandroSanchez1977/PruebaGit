package com.CDA.Personas.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.aspectj.bridge.IMessage;

import java.time.LocalDate;

public class PersonaDTO {
    @Size(min=6, max=8)
    private String dni;
    @NotBlank(message = "El Campo no puede estar en Blanco")
    private String nombres;
    @NotBlank(message = "El Campo no puede estar en Blanco")
    private String apellido;
    private LocalDate fechaNacimiento;
    private int edad;

    public PersonaDTO() {}

    public PersonaDTO(
            String dni,
            String nombres,
            String apellido,
            LocalDate fechaNacimiento,
            int edad) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.edad = edad;
    }



    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
}