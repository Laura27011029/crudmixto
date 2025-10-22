package com.empresa.empleados.service;

import com.empresa.empleados.entity.Proyecto;
import com.empresa.empleados.repository.ProyectoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProyectoService {

    @Autowired
    private ProyectoRepository proyectoRepository;

    public List<Proyecto> listarTodos() {
        return proyectoRepository.findAll();
    }

    public Proyecto guardar(Proyecto proyecto) {
        return proyectoRepository.save(proyecto);
    }

    public Proyecto buscarPorId(String id) {
        Optional<Proyecto> optional = proyectoRepository.findById(id);
        return optional.orElse(null);
    }

    public void eliminar(String id) {
        proyectoRepository.deleteById(id);
    }

    public List<Proyecto> buscarPorEmpleado(Long empleadoId) {
        return proyectoRepository.findByEmpleadoId(empleadoId);
    }
}
