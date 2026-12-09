package com.gestionnominas.model;

import com.gestionnominas.excepciones.DatosNoCorrectosException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "empleados")
public class Empleado extends Persona {

    @Column(name = "categoria")
    private int categoria;

    @Column(name = "anyos")
    public int anyos;

    public Empleado() {
    }

    public Empleado(String nombre, String dni, char sexo, int categoria, int anyos) throws DatosNoCorrectosException {
        super(nombre, dni, sexo);
        if (categoria < 1 || categoria > 10 || anyos < 0) {
            throw new DatosNoCorrectosException("Datos no correctos: Categoría (1-10) o años trabajados (<0) inválidos.");
        }
        this.categoria = categoria;
        this.anyos = anyos;
    }

    public Empleado(String nombre, String dni, char sexo) throws DatosNoCorrectosException {
        super(nombre, dni, sexo);
        this.categoria = 1;
        this.anyos = 0;
    }

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) throws DatosNoCorrectosException {
        if (categoria < 1 || categoria > 10) {
            throw new DatosNoCorrectosException("Datos no correctos: la categoría debe estar entre 1 y 10.");
        }
        this.categoria = categoria;
    }

    public int getAnyos() {
        return anyos;
    }

    public void setAnyos(int anyos) throws DatosNoCorrectosException {
        if (anyos < 0) {
            throw new DatosNoCorrectosException("Datos no correctos: los años trabajados no pueden ser negativos.");
        }
        this.anyos = anyos;
    }

    public void incrAnyo() {
        this.anyos++;
    }

    @Override
    public void imprime() {
        System.out.println("Nombre: " + this.nombre + "\nDni: " + this.dni + "\nSexo: " + this.sexo
                + "\nCategoria: " + this.categoria + "\nAños trabajados: " + this.anyos);
    }
}
