package com.gestionnominas.controller;

import com.gestionnominas.excepciones.DatosNoCorrectosException;
import com.gestionnominas.excepciones.EmpleadoNotFoundException;
import com.gestionnominas.model.Empleado;
import com.gestionnominas.model.Nomina;
import com.gestionnominas.service.IEmpleadoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/empleados")
@CrossOrigin
public class EmpleadoRestController {

    private final IEmpleadoService empleadoService;

    @Autowired
    public EmpleadoRestController(IEmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @GetMapping
    public ResponseEntity<List<Empleado>> obtenerTodos() {
        return ResponseEntity.ok(empleadoService.obtenerTodos());
    }

    @GetMapping("/{dni}")
    public ResponseEntity<Empleado> obtenerPorDni(@PathVariable String dni) {
        Empleado empleado = empleadoService.obtenerPorDni(dni);
        if (empleado == null) {
            throw new EmpleadoNotFoundException("No se encontró ningún empleado con DNI: " + dni);
        }
        return ResponseEntity.ok(empleado);
    }

    @GetMapping("/{dni}/salario")
    public ResponseEntity<Nomina> obtenerSalario(@PathVariable String dni) {
        int sueldo = empleadoService.obtenerSalario(dni);
        if (sueldo == -1) {
            throw new EmpleadoNotFoundException("No se encontró salario para el empleado con DNI: " + dni);
        }
        return ResponseEntity.ok(new Nomina(dni, sueldo));
    }

    @PostMapping
    public ResponseEntity<Empleado> crearEmpleado(@RequestBody Empleado empleado)
            throws DatosNoCorrectosException {
        Empleado creado = empleadoService.crearEmpleado(empleado);
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    @PutMapping("/{dni}")
    public ResponseEntity<Empleado> actualizarEmpleado(@PathVariable String dni,
                                                       @RequestBody Empleado datos)
            throws DatosNoCorrectosException {
        Empleado existente = empleadoService.obtenerPorDni(dni);
        if (existente == null) {
            throw new EmpleadoNotFoundException("No se encontró ningún empleado con DNI: " + dni);
        }
        String nombre = (datos.getNombre() != null && !datos.getNombre().trim().isEmpty())
                ? datos.getNombre()
                : existente.getNombre();
        char sexo = (datos.getSexo() != '\0' && !Character.isWhitespace(datos.getSexo()))
                ? datos.getSexo()
                : existente.getSexo();

        Empleado actualizado = new Empleado(nombre, dni, sexo, datos.getCategoria(), datos.getAnyos());
        empleadoService.actualizarEmpleado(actualizado);
        return ResponseEntity.ok(empleadoService.obtenerPorDni(dni));
    }

    @DeleteMapping("/{dni}")
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable String dni) {
        empleadoService.eliminarEmpleado(dni);
        return ResponseEntity.noContent().build();
    }
}
