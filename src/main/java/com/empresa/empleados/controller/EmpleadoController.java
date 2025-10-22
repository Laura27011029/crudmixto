package com.empresa.empleados.controller;

import com.empresa.empleados.entity.Empleado;
import com.empresa.empleados.service.EmpleadoService;
import com.empresa.empleados.util.ExcelExporter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

@Controller
@RequestMapping("/empleados")
public class EmpleadoController {

    private static final Logger logger = LoggerFactory.getLogger(EmpleadoController.class);

    @Autowired
    private EmpleadoService empleadoService;

    // Lista con manejo de excepciones: si falla, mostramos mensaje en la misma página
    @GetMapping
    public String listarEmpleados(Model model) {
        try {
            List<Empleado> empleados = empleadoService.listarTodos();
            model.addAttribute("empleados", empleados);
            return "empleados/lista";
        } catch (Exception e) {
            // log completo en consola (ver stacktrace)
            logger.error("Error al listar empleados", e);
            // devolvemos la vista de lista pero con lista vacía y mensaje de error
            model.addAttribute("empleados", Collections.emptyList());
            model.addAttribute("errorMessage", "Error al listar empleados: " + e.getMessage());
            return "empleados/lista";
        }
    }

    @GetMapping("/nuevo")
    public String nuevoEmpleado(Model model) {
        model.addAttribute("empleado", new Empleado());
        return "empleados/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Empleado empleado, Model model) {
        try {
            if (empleado.getId() == null && empleadoService.emailExiste(empleado.getEmail())) {
                model.addAttribute("errorMessage", "El email ya está registrado.");
                model.addAttribute("empleado", empleado);
                return "empleados/formulario";
            }
            empleadoService.guardar(empleado);
            return "redirect:/empleados";
        } catch (Exception e) {
            logger.error("Error al guardar empleado", e);
            model.addAttribute("errorMessage", "Error al guardar: " + e.getMessage());
            model.addAttribute("empleado", empleado);
            return "empleados/formulario";
        }
    }

    @GetMapping("/editar/{id}")
    public String editarEmpleado(@PathVariable Long id, Model model) {
        try {
            Empleado empleado = empleadoService.buscarPorId(id);
            if (empleado == null) {
                return "redirect:/empleados";
            }
            model.addAttribute("empleado", empleado);
            return "empleados/formulario";
        } catch (Exception e) {
            logger.error("Error al obtener empleado para editar", e);
            return "redirect:/empleados";
        }
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarEmpleado(@PathVariable Long id) {
        try {
            empleadoService.eliminar(id);
        } catch (Exception e) {
            logger.error("Error al eliminar empleado", e);
        }
        return "redirect:/empleados";
    }

    // Endpoint de diagnóstico rápido: devuelve OK y cantidad de registros o el error
    @GetMapping("/debug")
    @ResponseBody
    public String debug() {
        try {
            long count = empleadoService.contarEmpleados();
            return "OK - empleados en BD: " + count;
        } catch (Exception e) {
            logger.error("Debug error - no se pudo conectar a la BD", e);
            return "ERROR - " + e.getClass().getSimpleName() + ": " + e.getMessage();
        }
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam("termino") String termino, Model model) {
    List<Empleado> empleados = empleadoService.buscarPorNombreOCargo(termino);
    model.addAttribute("empleados", empleados);
    return "empleados/lista";
    }

    @GetMapping("/exportar")
    public ResponseEntity<InputStreamResource> exportarExcel() throws IOException {
    List<Empleado> empleados = empleadoService.listarTodos();
    ByteArrayInputStream in = ExcelExporter.empleadosToExcel(empleados);

    HttpHeaders headers = new HttpHeaders();
    headers.add("Content-Disposition", "attachment; filename=empleados.xlsx");

    return ResponseEntity
            .ok()
            .headers(headers)
            .contentType(MediaType.parseMediaType("application/vnd.ms-excel"))
            .body(new InputStreamResource(in));
}


}
