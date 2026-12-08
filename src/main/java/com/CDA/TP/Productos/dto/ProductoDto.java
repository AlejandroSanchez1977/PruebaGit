package com.CDA.TP.Productos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class ProductoDto {
    Long id;
    @NotBlank(message = "El nombre no puede estar vacio")
    @Size(min = 3, max = 20)
    String nombre;
    @NotBlank(message = "La Descripcion no puede estar vacio")
    @Size(min = 3, max = 50)
    String descripcion;
    BigDecimal precio;
    Integer stock;

    public ProductoDto() {}

    public ProductoDto(Long id, String nombre, String descripcion, BigDecimal precio, Integer stock) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
    }

    public Long getId() {

        return id;
    }

    public void setId(Long id) {

        this.id = id;
    }

    public String getNombre() {

        return nombre;
    }

    public void setNombre(String nombre) {

        this.nombre = nombre;
    }

    public String getDescripcion() {

        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {

        this.precio = precio;
    }

    public Integer getStock() {

        return stock;
    }

    public void setStock(Integer stock) {

        this.stock = stock;
    }


}



