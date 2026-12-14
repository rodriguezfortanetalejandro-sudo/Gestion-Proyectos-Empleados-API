package com.example.gestion_proyecto_api.repository;

import com.example.gestion_proyecto_api.entity.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProyectoRepository extends JpaRepository<Proyecto, Integer> {

    @Query("""
        SELECT p FROM Proyecto p
        WHERE (:nombre IS NULL OR :nombre = '' OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')))
          AND (:estado IS NULL OR :estado = '' OR LOWER(p.estado) = LOWER(:estado))
    """)
    List<Proyecto> buscarConFiltros(@Param("nombre") String nombre, @Param("estado") String estado);

    long countByEstadoIgnoreCase(String estado);

    @Query(value = """
        SELECT
            p.nombre AS proyecto_nombre,
            p.estado AS proyecto_estado,
            CONCAT(e.nombre, ' ', e.apellidos) AS empleado_nombre_completo,
            e.departamento AS departamento,
            ep.rol AS rol,
            ep.horas_asignadas AS horas_asignadas
        FROM proyectos p
        INNER JOIN empleado_proyecto ep ON p.id = ep.proyecto_id
        INNER JOIN empleados e ON ep.empleado_id = e.id
    """, nativeQuery = true)
    List<Object[]> obtenerProyectosConEmpleadosInnerJoin();
}