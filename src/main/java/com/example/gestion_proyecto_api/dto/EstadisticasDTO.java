package com.example.gestion_proyecto_api.dto;

public record EstadisticasDTO(
    long total_empleados,
    long total_proyectos,
    long proyectos_activos,
    long proyectos_finalizados,
    long empleados_sin_proyectos,
    long total_horas_asignadas
) {}