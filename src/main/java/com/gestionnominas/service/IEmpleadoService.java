package com.gestionnominas.service;

import com.gestionnominas.model.Empleado;
import java.util.List;

public interface IEmpleadoService {

    List<Empleado> obtenerTodos();

    Empleado obtenerPorDni(String dni);

    boolean actualizarEmpleado(Empleado emp);

    int obtenerSalario(String dni);
}
