package com.example.gestion_proyecto_api.controller;

import com.example.gestion_proyecto_api.entity.EmpleadoProyecto;
import com.example.gestion_proyecto_api.service.EmpleadoProyectoService;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/asignaciones")
public class EmpleadoProyectoController {

    private final EmpleadoProyectoService empleadoProyectoService;

    public EmpleadoProyectoController(EmpleadoProyectoService empleadoProyectoService) {
        this.empleadoProyectoService = empleadoProyectoService;
    }

    @GetMapping
    public List<EmpleadoProyecto> listarTodas() {
        return empleadoProyectoService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoProyecto> buscarPorId(@PathVariable Integer id) {
        return empleadoProyectoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/total-horas")
    public long totalHorasAsignadas() {
        return empleadoProyectoService.totalHorasAsignadas();
    }

    @PostMapping
    public ResponseEntity<?> crearAsignacion(@RequestBody Map<String, Object> body) {
        try {
            Integer empleadoId = Integer.valueOf(body.get("empleadoId").toString());
            Integer proyectoId = Integer.valueOf(body.get("proyectoId").toString());
            Integer horasAsignadas = Integer.valueOf(body.get("horasAsignadas").toString());
            LocalDate fechaAsignacion = body.get("fechaAsignacion") != null
                    ? LocalDate.parse(body.get("fechaAsignacion").toString())
                    : LocalDate.now();
            String rol = body.get("rol") != null ? body.get("rol").toString() : "COLABORADOR";

            EmpleadoProyecto creada = empleadoProyectoService.crearAsignacion(
                    empleadoId, proyectoId, horasAsignadas, fechaAsignacion, rol);
            return ResponseEntity.status(HttpStatus.CREATED).body(creada);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAsignacion(@PathVariable Integer id) {
        if (!empleadoProyectoService.eliminarAsignacion(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}