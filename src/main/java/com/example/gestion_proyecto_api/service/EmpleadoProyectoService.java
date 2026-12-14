package com.example.gestion_proyecto_api.service;

import com.example.gestion_proyecto_api.entity.Empleado;
import com.example.gestion_proyecto_api.entity.EmpleadoProyecto;
import com.example.gestion_proyecto_api.entity.Proyecto;
import com.example.gestion_proyecto_api.repository.EmpleadoProyectoRepository;
import com.example.gestion_proyecto_api.repository.EmpleadoRepository;
import com.example.gestion_proyecto_api.repository.ProyectoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class EmpleadoProyectoService {

    private final EmpleadoProyectoRepository empleadoProyectoRepository;
    private final EmpleadoRepository empleadoRepository;
    private final ProyectoRepository proyectoRepository;

    public EmpleadoProyectoService(
            EmpleadoProyectoRepository empleadoProyectoRepository,
            EmpleadoRepository empleadoRepository,
            ProyectoRepository proyectoRepository) {
        this.empleadoProyectoRepository = empleadoProyectoRepository;
        this.empleadoRepository = empleadoRepository;
        this.proyectoRepository = proyectoRepository;
    }

    public List<EmpleadoProyecto> listarTodas() {
        return empleadoProyectoRepository.findAll();
    }

    public Optional<EmpleadoProyecto> buscarPorId(Integer id) {
        return empleadoProyectoRepository.findById(id);
    }

    public long totalHorasAsignadas() {
        return empleadoProyectoRepository.sumarHorasAsignadas();
    }

    public EmpleadoProyecto crearAsignacion(
            Integer empleadoId,
            Integer proyectoId,
            Integer horasAsignadas,
            java.time.LocalDate fechaAsignacion,
            String rol) {

        Empleado empleado = empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new IllegalArgumentException("No existe el empleado con id " + empleadoId));

        Proyecto proyecto = proyectoRepository.findById(proyectoId)
                .orElseThrow(() -> new IllegalArgumentException("No existe el proyecto con id " + proyectoId));

        if (empleadoProyectoRepository.existsByEmpleadoIdAndProyectoId(empleadoId, proyectoId)) {
            throw new IllegalStateException("El empleado ya está asignado a este proyecto");
        }

        EmpleadoProyecto asignacion = new EmpleadoProyecto();
        asignacion.setEmpleado(empleado);
        asignacion.setProyecto(proyecto);
        asignacion.setHorasAsignadas(horasAsignadas);
        asignacion.setFechaAsignacion(fechaAsignacion);
        asignacion.setRol(rol);

        return empleadoProyectoRepository.save(asignacion);
    }

    public boolean eliminarAsignacion(Integer id) {
        if (!empleadoProyectoRepository.existsById(id)) {
            return false;
        }
        empleadoProyectoRepository.deleteById(id);
        return true;
    }
}