package com.gestionnominas.controller;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class EmpleadoForm {

    private String dni;
    private String nombre;
    private char sexo;

    @NotNull(message = "La categoría es obligatoria.")
    @Min(value = 1, message = "La categoría mínima es 1.")
    @Max(value = 10, message = "La categoría máxima es 10.")
    private Integer categoria;

    @NotNull(message = "Los años trabajados son obligatorios.")
    @Min(value = 0, message = "Los años trabajados no pueden ser negativos.")
    private Integer anyos;

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public Integer getCategoria() {
        return categoria;
    }

    public void setCategoria(Integer categoria) {
        this.categoria = categoria;
    }

    public Integer getAnyos() {
        return anyos;
    }

    public void setAnyos(Integer anyos) {
        this.anyos = anyos;
    }
}
