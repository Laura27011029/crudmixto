package com.empresa.empleados.service;

import com.empresa.empleados.entity.Empleado;
import com.empresa.empleados.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    public List<Empleado> listarTodos() {
        return empleadoRepository.findAll();
    }

    public Empleado guardar(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    public List<Empleado> buscarPorNombreOCargo(String termino) {
        return empleadoRepository.findByNombreContainingIgnoreCaseOrCargoContainingIgnoreCase(termino, termino);
    }

    public Empleado buscarPorId(Long id) {
        Optional<Empleado> optional = empleadoRepository.findById(id);
        return optional.orElse(null);
    }

    public void eliminar(Long id) {
        empleadoRepository.deleteById(id);
    }

    public boolean emailExiste(String email) {
        return empleadoRepository.existsByEmail(email);
    }

    // <-- Método nuevo para debug / chequear conexión a BD
    public long contarEmpleados() {
        return empleadoRepository.count();
    }
}
