package com.gestionnominas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public class Persona {

    @Column(name = "nombre", nullable = false, length = 50)
    public String nombre;

    @Id
    @Column(name = "dni", nullable = false, length = 9)
    public String dni;

    @Column(name = "sexo", nullable = false, length = 1)
    public char sexo;

    public Persona() {
    }

    public Persona(String nombre, String dni, char sexo) {
        this.nombre = nombre;
        this.dni = dni;
        this.sexo = sexo;
    }

    public Persona(String nombre, char sexo) {
        this.nombre = nombre;
        this.sexo = sexo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public void imprime() {
        System.out.println("Nombre: " + this.nombre + " - DNI: " + this.dni);
    }
}
