package com.example.gestion_proyecto_api.service;

import com.example.gestion_proyecto_api.entity.Empleado;
import com.example.gestion_proyecto_api.repository.EmpleadoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    public List<Empleado> listarTodos() {
        return empleadoRepository.findAll();
    }

    public Optional<Empleado> buscarPorId(Integer id) {
        return empleadoRepository.findById(id);
    }

    public Empleado guardar(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    public Optional<Empleado> actualizar(Integer id, Empleado datosActualizados) {
        return empleadoRepository.findById(id).map(existente -> {
            existente.setNombre(datosActualizados.getNombre());
            existente.setApellidos(datosActualizados.getApellidos());
            existente.setEmail(datosActualizados.getEmail());
            existente.setDepartamento(datosActualizados.getDepartamento());
            existente.setSalario(datosActualizados.getSalario());
            return empleadoRepository.save(existente);
        });
    }

    public boolean eliminar(Integer id) {
        if (!empleadoRepository.existsById(id)) {
            return false;
        }
        empleadoRepository.deleteById(id);
        return true;
    }
}