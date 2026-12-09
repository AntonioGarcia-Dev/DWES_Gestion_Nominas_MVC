package com.gestionnominas.controller;

import com.gestionnominas.dto.EmpleadoDTO;
import com.gestionnominas.dto.EmpleadoMapper;
import com.gestionnominas.dto.NominaDTO;
import com.gestionnominas.excepciones.DatosNoCorrectosException;
import com.gestionnominas.excepciones.EmpleadoNotFoundException;
import com.gestionnominas.model.Empleado;
import com.gestionnominas.service.IEmpleadoService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/empleados")
@CrossOrigin
public class EmpleadoRestController {

    private final IEmpleadoService empleadoService;
    private final EmpleadoMapper empleadoMapper;

    @Autowired
    public EmpleadoRestController(IEmpleadoService empleadoService, EmpleadoMapper empleadoMapper) {
        this.empleadoService = empleadoService;
        this.empleadoMapper = empleadoMapper;
    }

    @GetMapping
    public ResponseEntity<List<EmpleadoDTO>> obtenerTodos(
            @RequestParam(required = false) Integer categoria) {
        List<Empleado> empleados = (categoria != null)
                ? empleadoService.obtenerPorCategoria(categoria)
                : empleadoService.obtenerTodos();

        List<EmpleadoDTO> resultado = empleados.stream()
                .map(empleadoMapper::toDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/{dni}")
    public ResponseEntity<EmpleadoDTO> obtenerPorDni(@PathVariable String dni) {
        Empleado empleado = empleadoService.obtenerPorDni(dni);
        if (empleado == null) {
            throw new EmpleadoNotFoundException("No se encontró ningún empleado con DNI: " + dni);
        }
        return ResponseEntity.ok(empleadoMapper.toDto(empleado));
    }

    @GetMapping("/{dni}/salario")
    public ResponseEntity<NominaDTO> obtenerSalario(@PathVariable String dni) {
        int sueldo = empleadoService.obtenerSalario(dni);
        if (sueldo == -1) {
            throw new EmpleadoNotFoundException("No se encontró salario para el empleado con DNI: " + dni);
        }
        return ResponseEntity.ok(empleadoMapper.toNominaDto(dni, sueldo));
    }

    @PostMapping
    public ResponseEntity<EmpleadoDTO> crearEmpleado(@Valid @RequestBody EmpleadoDTO empleadoDto)
            throws DatosNoCorrectosException {
        Empleado nuevo = empleadoMapper.toEntity(empleadoDto);
        Empleado creado = empleadoService.crearEmpleado(nuevo);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{dni}")
                .buildAndExpand(creado.getDni())
                .toUri();

        return ResponseEntity.created(location).body(empleadoMapper.toDto(creado));
    }

    @PutMapping("/{dni}")
    public ResponseEntity<EmpleadoDTO> actualizarEmpleado(@PathVariable String dni,
                                                          @Valid @RequestBody EmpleadoDTO datos)
            throws DatosNoCorrectosException {
        Empleado existente = empleadoService.obtenerPorDni(dni);
        if (existente == null) {
            throw new EmpleadoNotFoundException("No se encontró ningún empleado con DNI: " + dni);
        }
        datos.setDni(dni);
        Empleado actualizado = empleadoMapper.toEntity(datos);
        empleadoService.actualizarEmpleado(actualizado);

        return ResponseEntity.ok(empleadoMapper.toDto(empleadoService.obtenerPorDni(dni)));
    }

    @DeleteMapping("/{dni}")
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable String dni) {
        empleadoService.eliminarEmpleado(dni);
        return ResponseEntity.noContent().build();
    }
}
