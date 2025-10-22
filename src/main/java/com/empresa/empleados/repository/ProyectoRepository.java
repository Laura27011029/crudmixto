package com.empresa.empleados.repository;

import com.empresa.empleados.entity.Proyecto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProyectoRepository extends MongoRepository<Proyecto, String> {
    List<Proyecto> findByEmpleadoId(Long empleadoId);
}
