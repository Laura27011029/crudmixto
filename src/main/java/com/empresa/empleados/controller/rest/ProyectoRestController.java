package com.empresa.empleados.controller.rest;

import com.empresa.empleados.entity.Proyecto;
import com.empresa.empleados.service.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
@CrossOrigin(origins = "*")
public class ProyectoRestController {

    @Autowired
    private ProyectoService proyectoService;

    @GetMapping
    public List<Proyecto> listar() {
        return proyectoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Proyecto obtenerPorId(@PathVariable String id) {
        return proyectoService.buscarPorId(id);
    }

    @PostMapping
    public Proyecto crear(@RequestBody Proyecto proyecto) {
        proyectoService.guardar(proyecto);
        return proyecto;
    }

    @PutMapping("/{id}")
    public Proyecto actualizar(@PathVariable String id, @RequestBody Proyecto proyecto) {
        Proyecto existente = proyectoService.buscarPorId(id);
        if (existente != null) {
            proyecto.setId(id);
            proyectoService.guardar(proyecto);
            return proyecto;
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id) {
        proyectoService.eliminar(id);
    }
}
