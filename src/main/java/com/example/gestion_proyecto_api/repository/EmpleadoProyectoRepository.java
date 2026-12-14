package com.example.gestion_proyecto_api.repository;

import com.example.gestion_proyecto_api.entity.EmpleadoProyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EmpleadoProyectoRepository extends JpaRepository<EmpleadoProyecto, Integer> {

    boolean existsByEmpleadoIdAndProyectoId(Integer empleadoId, Integer proyectoId);

    boolean existsByEmpleadoIdAndProyectoIdAndIdNot(Integer empleadoId, Integer proyectoId, Integer id);

    @Query("SELECT COALESCE(SUM(ep.horasAsignadas), 0) FROM EmpleadoProyecto ep")
    long sumarHorasAsignadas();
}