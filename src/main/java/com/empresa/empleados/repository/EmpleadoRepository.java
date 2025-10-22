package com.empresa.empleados.repository;

import com.empresa.empleados.entity.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    // Buscar por nombre o cargo (opcional para reto)
    boolean existsByEmail(String email);
    List<Empleado> findByNombreContainingIgnoreCaseOrCargoContainingIgnoreCase(String nombre, String cargo);
}
