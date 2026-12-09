package com.gestionnominas.service;

import com.gestionnominas.excepciones.DatosNoCorrectosException;
import com.gestionnominas.excepciones.EmpleadoConflictException;
import com.gestionnominas.excepciones.EmpleadoNotFoundException;
import com.gestionnominas.model.Empleado;
import com.gestionnominas.model.Nomina;
import com.gestionnominas.repository.EmpleadoRepository;
import com.gestionnominas.repository.NominaRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmpleadoService implements IEmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private NominaRepository nominaRepository;

    @Override
    public List<Empleado> obtenerTodos() {
        List<Empleado> lista = new ArrayList<>();
        empleadoRepository.findAll().forEach(lista::add);
        return lista;
    }

    @Override
    public Empleado obtenerPorDni(String dni) {
        return empleadoRepository.findById(dni).orElse(null);
    }

    @Override
    @Transactional
    public Empleado crearEmpleado(Empleado emp) throws DatosNoCorrectosException {
        if (emp == null || emp.getDni() == null || emp.getDni().trim().isEmpty()) {
            throw new DatosNoCorrectosException("El DNI del empleado es obligatorio.");
        }
        if (emp.getNombre() == null || emp.getNombre().trim().isEmpty()) {
            throw new DatosNoCorrectosException("El nombre del empleado es obligatorio.");
        }
        if (emp.getSexo() == '\0' || Character.isWhitespace(emp.getSexo())) {
            throw new DatosNoCorrectosException("El sexo del empleado es obligatorio.");
        }
        if (emp.getCategoria() < 1 || emp.getCategoria() > 10 || emp.getAnyos() < 0) {
            throw new DatosNoCorrectosException("Categoría (1-10) o años trabajados (>=0) inválidos.");
        }
        if (empleadoRepository.existsById(emp.getDni())) {
            throw new EmpleadoConflictException("Ya existe un empleado con DNI: " + emp.getDni());
        }

        Empleado guardado = empleadoRepository.save(emp);
        int sueldo = Nomina.sueldo(guardado);
        nominaRepository.save(new Nomina(guardado.getDni(), sueldo));

        return guardado;
    }

    @Override
    @Transactional
    public boolean actualizarEmpleado(Empleado emp) {
        if (emp == null || !empleadoRepository.existsById(emp.getDni())) {
            return false;
        }
        empleadoRepository.save(emp);

        int nuevoSueldo = Nomina.sueldo(emp);
        Nomina nomina = nominaRepository.findById(emp.getDni())
                .orElse(new Nomina(emp.getDni(), nuevoSueldo));
        nomina.setSueldo(nuevoSueldo);
        nominaRepository.save(nomina);

        return true;
    }

    @Override
    @Transactional
    public void eliminarEmpleado(String dni) {
        if (!empleadoRepository.existsById(dni)) {
            throw new EmpleadoNotFoundException("No se encontró ningún empleado con DNI: " + dni);
        }
        if (nominaRepository.existsById(dni)) {
            nominaRepository.deleteById(dni);
        }
        empleadoRepository.deleteById(dni);
    }

    @Override
    public int obtenerSalario(String dni) {
        return nominaRepository.findById(dni)
                .map(Nomina::getSueldo)
                .orElse(-1);
    }

    @Override
    public List<Empleado> obtenerPorCategoria(int categoria) {
        return empleadoRepository.findByCategoria(categoria);
    }
}
