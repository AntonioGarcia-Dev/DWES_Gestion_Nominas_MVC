package com.gestionnominas.service;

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
    public int obtenerSalario(String dni) {
        return nominaRepository.findById(dni)
                .map(Nomina::getSueldo)
                .orElse(-1);
    }
}
