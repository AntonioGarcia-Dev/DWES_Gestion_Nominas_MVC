package com.gestionnominas.dto;

public class NominaDTO {

    private String dni;
    private Integer sueldo;

    public NominaDTO() {
    }

    public NominaDTO(String dni, Integer sueldo) {
        this.dni = dni;
        this.sueldo = sueldo;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public Integer getSueldo() {
        return sueldo;
    }

    public void setSueldo(Integer sueldo) {
        this.sueldo = sueldo;
    }
}
