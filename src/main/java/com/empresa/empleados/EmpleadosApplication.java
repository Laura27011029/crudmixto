package com.empresa.empleados;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.empresa.empleados.repository", includeFilters = @ComponentScan.Filter(type = FilterType.REGEX, pattern = ".*EmpleadoRepository"))
@EnableMongoRepositories(basePackages = "com.empresa.empleados.repository", includeFilters = @ComponentScan.Filter(type = FilterType.REGEX, pattern = ".*ProyectoRepository"))
public class EmpleadosApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmpleadosApplication.class, args);
    }
}
