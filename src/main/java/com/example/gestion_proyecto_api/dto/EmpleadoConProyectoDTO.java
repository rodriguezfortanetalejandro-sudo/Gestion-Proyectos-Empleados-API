package com.example.gestion_proyecto_api.dto;

import java.math.BigDecimal;

public record EmpleadoConProyectoDTO(
    Integer empleado_id,
    String empleado_nombre_completo,
    String email,
    String departamento,
    BigDecimal salario,
    Integer proyecto_id,
    String proyecto_nombre,
    String proyecto_estado,
    String rol,
    Integer horas_asignadas
) {}