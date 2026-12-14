package com.example.gestion_proyecto_api.dto;

public record ProyectoConEmpleadoDTO(
    String proyecto_nombre,
    String proyecto_estado,
    String empleado_nombre_completo,
    String departamento,
    String rol,
    Integer horas_asignadas
) {}