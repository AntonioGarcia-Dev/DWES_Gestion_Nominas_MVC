package com.gestionnominas.service;

import com.gestionnominas.excepciones.DatosNoCorrectosException;
import com.gestionnominas.model.Empleado;
import java.util.List;

public interface IEmpleadoService {

    List<Empleado> obtenerTodos();

    Empleado obtenerPorDni(String dni);

    Empleado crearEmpleado(Empleado emp) throws DatosNoCorrectosException;

    boolean actualizarEmpleado(Empleado emp);

    void eliminarEmpleado(String dni);

    int obtenerSalario(String dni);

    List<Empleado> obtenerPorCategoria(int categoria);
}
