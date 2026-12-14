package com.example.gestion_proyecto_api.repository;

import com.example.gestion_proyecto_api.entity.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {

    @Query("""
        SELECT e FROM Empleado e
        WHERE LOWER(e.nombre) LIKE LOWER(CONCAT('%', :q, '%'))
           OR LOWER(e.apellidos) LIKE LOWER(CONCAT('%', :q, '%'))
           OR LOWER(e.departamento) LIKE LOWER(CONCAT('%', :q, '%'))
    """)
    List<Empleado> buscarPorNombreODepartamento(@Param("q") String q);

    @Query(value = """
        SELECT COUNT(*)
        FROM empleados e
        LEFT JOIN empleado_proyecto ep ON e.id = ep.empleado_id
        WHERE ep.id IS NULL
    """, nativeQuery = true)
    long contarEmpleadosSinProyectos();

    @Query(value = """
        SELECT
            e.id AS empleado_id,
            CONCAT(e.nombre, ' ', e.apellidos) AS empleado_nombre_completo,
            e.email AS email,
            e.departamento AS departamento,
            e.salario AS salario,
            p.id AS proyecto_id,
            p.nombre AS proyecto_nombre,
            p.estado AS proyecto_estado,
            ep.rol AS rol,
            ep.horas_asignadas AS horas_asignadas
        FROM empleados e
        LEFT JOIN empleado_proyecto ep ON e.id = ep.empleado_id
        LEFT JOIN proyectos p ON ep.proyecto_id = p.id
    """, nativeQuery = true)
    List<Object[]> obtenerEmpleadosConProyectosLeftJoin();
}