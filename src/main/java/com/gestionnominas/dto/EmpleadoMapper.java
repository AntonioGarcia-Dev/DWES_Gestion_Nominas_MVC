package com.gestionnominas.dto;

import com.gestionnominas.excepciones.DatosNoCorrectosException;
import com.gestionnominas.model.Empleado;
import org.springframework.stereotype.Component;

@Component
public class EmpleadoMapper {

    public EmpleadoDTO toDto(Empleado empleado) {
        if (empleado == null) {
            return null;
        }
        return new EmpleadoDTO(
                empleado.getDni(),
                empleado.getNombre(),
                String.valueOf(empleado.getSexo()),
                empleado.getCategoria(),
                empleado.getAnyos()
        );
    }

    public Empleado toEntity(EmpleadoDTO dto) throws DatosNoCorrectosException {
        if (dto == null) {
            throw new DatosNoCorrectosException("Los datos del empleado no pueden estar vacíos.");
        }
        if (dto.getDni() == null || dto.getDni().trim().isEmpty()) {
            throw new DatosNoCorrectosException("El DNI del empleado es obligatorio.");
        }
        if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
            throw new DatosNoCorrectosException("El nombre del empleado es obligatorio.");
        }
        if (dto.getSexo() == null || dto.getSexo().trim().isEmpty()) {
            throw new DatosNoCorrectosException("El sexo del empleado es obligatorio.");
        }
        if (dto.getCategoria() == null || dto.getAnyos() == null) {
            throw new DatosNoCorrectosException("La categoría y los años trabajados son obligatorios.");
        }

        return new Empleado(
                dto.getNombre().trim(),
                dto.getDni().trim(),
                dto.getSexo().trim().charAt(0),
                dto.getCategoria(),
                dto.getAnyos()
        );
    }

    public NominaDTO toNominaDto(String dni, Integer sueldo) {
        return new NominaDTO(dni, sueldo);
    }
}
