package com.empresa.empleados.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "proyectos")
public class Proyecto {

    @Id
    private String id;
    private String nombre;
    private String descripcion;
    private String estado;  // Ejemplo: "En curso", "Completado"
    private Long empleadoId; // ID del empleado asignado (desde MySQL)

    // Constructor vacío
    public Proyecto() {}

    // Constructor completo
    public Proyecto(String nombre, String descripcion, String estado, Long empleadoId) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
        this.empleadoId = empleadoId;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getEmpleadoId() {
        return empleadoId;
    }

    public void setEmpleadoId(Long empleadoId) {
        this.empleadoId = empleadoId;
    }
}
