package com.gestionnominas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "nominas")
public class Nomina {

    private static final int[] SUELDO_BASE = {
            50000, 70000, 90000, 110000, 130000, 150000, 170000, 190000, 210000, 230000
    };

    @Id
    @Column(name = "dni", nullable = false, length = 9)
    private String dni;

    @Column(name = "sueldo")
    private Integer sueldo;

    public Nomina() {
    }

    public Nomina(String dni, Integer sueldo) {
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

    public static int sueldo(Empleado e) {
        return SUELDO_BASE[e.getCategoria() - 1] + 5000 * e.getAnyos();
    }
}
