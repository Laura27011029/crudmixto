package com.empresa.empleados.controller;

import com.empresa.empleados.entity.Proyecto;
import com.empresa.empleados.service.ProyectoService;
import com.empresa.empleados.service.EmpleadoService;
import com.empresa.empleados.entity.Empleado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/proyectos")
public class ProyectoController {

    @Autowired
    private ProyectoService proyectoService;

    @Autowired
    private EmpleadoService empleadoService;

    @GetMapping
    public String listarProyectos(Model model) {
        try {
            List<Proyecto> proyectos = proyectoService.listarTodos();
            model.addAttribute("proyectos", proyectos);
            return "proyectos/lista";
        } catch (Exception e) {
            model.addAttribute("proyectos", Collections.emptyList());
            model.addAttribute("errorMessage", "Error al listar proyectos: " + e.getMessage());
            return "proyectos/lista";
        }
    }

    @GetMapping("/nuevo")
    public String nuevoProyecto(Model model) {
        model.addAttribute("proyecto", new Proyecto());
        model.addAttribute("empleados", empleadoService.listarTodos());
        return "proyectos/formulario";
    }

    @PostMapping("/guardar")
    public String guardarProyecto(@ModelAttribute Proyecto proyecto) {
        proyectoService.guardar(proyecto);
        return "redirect:/proyectos";
    }

    @GetMapping("/editar/{id}")
    public String editarProyecto(@PathVariable String id, Model model) {
        Proyecto proyecto = proyectoService.buscarPorId(id);
        if (proyecto == null) {
            return "redirect:/proyectos";
        }
        model.addAttribute("proyecto", proyecto);
        model.addAttribute("empleados", empleadoService.listarTodos());
        return "proyectos/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarProyecto(@PathVariable String id) {
        proyectoService.eliminar(id);
        return "redirect:/proyectos";
    }

    // Ver proyectos de un empleado
    @GetMapping("/empleado/{empleadoId}")
    public String proyectosPorEmpleado(@PathVariable Long empleadoId, Model model) {
        List<Proyecto> proyectos = proyectoService.buscarPorEmpleado(empleadoId);
        Empleado empleado = empleadoService.buscarPorId(empleadoId);
        model.addAttribute("empleado", empleado);
        model.addAttribute("proyectos", proyectos);
        return "proyectos/por-empleado";
    }

    @GetMapping("/reporte")
    public String reporteProyectos(Model model) {
    try {
     // Obtener todos los empleados y proyectos
        List<Empleado> empleados = empleadoService.listarTodos();
        List<Proyecto> proyectos = proyectoService.listarTodos();

        // Combinar la información
        model.addAttribute("empleados", empleados);
        model.addAttribute("proyectos", proyectos);
        return "proyectos/reporte";
    } catch (Exception e) {
        model.addAttribute("errorMessage", "Error al generar el reporte: " + e.getMessage());
        return "proyectos/reporte";
    }
}

}
