package com.gestionnominas.repository;

import com.gestionnominas.model.Empleado;
import org.springframework.data.repository.CrudRepository;

public interface EmpleadoRepository extends CrudRepository<Empleado, String> {
}
