package com.gestionnominas.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EmpleadoDTO {

    @NotBlank(message = "El DNI es obligatorio.")
    @Size(max = 9, message = "El DNI no puede superar los 9 caracteres.")
    private String dni;

    @NotBlank(message = "El nombre es obligatorio.")
    private String nombre;

    @NotBlank(message = "El sexo es obligatorio.")
    @Size(min = 1, max = 1, message = "El sexo debe ser un único carácter (ej. M o F).")
    private String sexo;

    @NotNull(message = "La categoría es obligatoria.")
    @Min(value = 1, message = "La categoría mínima es 1.")
    @Max(value = 10, message = "La categoría máxima es 10.")
    private Integer categoria;

    @NotNull(message = "Los años trabajados son obligatorios.")
    @Min(value = 0, message = "Los años trabajados no pueden ser negativos.")
    private Integer anyos;

    public EmpleadoDTO() {
    }

    public EmpleadoDTO(String dni, String nombre, String sexo, Integer categoria, Integer anyos) {
        this.dni = dni;
        this.nombre = nombre;
        this.sexo = sexo;
        this.categoria = categoria;
        this.anyos = anyos;
    }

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

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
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
