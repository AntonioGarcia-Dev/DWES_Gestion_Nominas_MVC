package com.gestionnominas.controller;

import com.gestionnominas.excepciones.DatosNoCorrectosException;
import com.gestionnominas.model.Empleado;
import com.gestionnominas.service.IEmpleadoService;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EmpleadoController {

    @Autowired
    private IEmpleadoService empleadoService;

    @GetMapping({"/", "/inicio"})
    public String inicio() {
        return "inicio";
    }

    @GetMapping("/empleados")
    public String listarEmpleados(Model model) {
        List<Empleado> lista = empleadoService.obtenerTodos();
        model.addAttribute("empleados", lista);
        return "listar";
    }

    @GetMapping("/empleados/salario")
    public String mostrarFormularioSalario() {
        return "buscarSalario";
    }

    @PostMapping("/empleados/salario")
    public String consultarSalario(@RequestParam("dni") String dni, Model model) {
        String dniLimpio = (dni != null) ? dni.trim() : "";
        int salario = empleadoService.obtenerSalario(dniLimpio);
        model.addAttribute("dni", dniLimpio);
        model.addAttribute("salario", salario);
        return "mostrarSalario";
    }

    @GetMapping("/empleados/modificar")
    public String mostrarFormularioBuscarModificar() {
        return "buscarModificar";
    }

    @PostMapping("/empleados/modificar/buscar")
    public String buscarParaModificar(@RequestParam("dni") String dni, Model model)
            throws DatosNoCorrectosException {
        String dniLimpio = (dni != null) ? dni.trim() : "";
        Empleado emp = empleadoService.obtenerPorDni(dniLimpio);

        if (emp == null) {
            throw new DatosNoCorrectosException("No se ha encontrado un empleado con el DNI: " + dniLimpio);
        }

        EmpleadoForm form = new EmpleadoForm();
        form.setDni(emp.getDni());
        form.setNombre(emp.getNombre());
        form.setSexo(emp.getSexo());
        form.setCategoria(emp.getCategoria());
        form.setAnyos(emp.getAnyos());

        model.addAttribute("empleadoForm", form);
        return "formularioModificar";
    }

    @PostMapping("/empleados/modificar/actualizar")
    public String actualizarEmpleado(@Valid @ModelAttribute("empleadoForm") EmpleadoForm form,
                                     BindingResult result,
                                     Model model) throws Exception {
        Empleado emp = empleadoService.obtenerPorDni(form.getDni());
        if (emp == null) {
            throw new DatosNoCorrectosException("No se ha encontrado un empleado con el DNI: " + form.getDni());
        }

        if (result.hasErrors()) {
            form.setNombre(emp.getNombre());
            form.setSexo(emp.getSexo());
            return "formularioModificar";
        }

        emp.setCategoria(form.getCategoria());
        emp.setAnyos(form.getAnyos());

        boolean actualizado = empleadoService.actualizarEmpleado(emp);
        if (!actualizado) {
            throw new Exception("Error al actualizar el empleado en la base de datos.");
        }

        return "redirect:/empleados";
    }

    @ExceptionHandler(Exception.class)
    public String manejarError(Exception ex, Model model) {
        String mensaje = (ex != null && ex.getMessage() != null)
                ? ex.getMessage()
                : "Error procesando la solicitud.";
        model.addAttribute("error", mensaje);
        return "error";
    }
}
