package com.gestionnominas.repository;

import com.gestionnominas.model.Empleado;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface EmpleadoRepository extends CrudRepository<Empleado, String> {
    List<Empleado> findByCategoria(int categoria);
}
