package com.centro_medico.backend.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.centro_medico.backend.dtos.PacienteRequest;
import com.centro_medico.backend.dtos.PacienteResponse;
import com.centro_medico.backend.exceptions.BusinessException;
import com.centro_medico.backend.exceptions.ResourceNotFoundException;
import com.centro_medico.backend.mappers.PacienteMapper;
import com.centro_medico.backend.models.entities.Paciente;
import com.centro_medico.backend.repositories.PacienteRepository;

@Service
public class PacienteServiceImpl implements PacienteService {
    private final PacienteRepository pacienteRepository;
    private final PacienteMapper pacienteMapper;

    public PacienteServiceImpl(PacienteRepository pacienteRepository, PacienteMapper pacienteMapper) {
        this.pacienteRepository = pacienteRepository;
        this.pacienteMapper = pacienteMapper;
    }

    @Override
    public PacienteResponse createPaciente(PacienteRequest pacienteRequest) {
        if (existsByDni(pacienteRequest.dni())) {
            throw new BusinessException("Ya existe un paciente con ese DNI");
        }

        if (pacienteRequest.email() != null && !pacienteRequest.email().isBlank() &&
                existsByEmail(pacienteRequest.email())) {
            throw new BusinessException("Ya existe un paciente con ese email");
        }

        Paciente paciente = pacienteMapper.toEntity(pacienteRequest);
        Paciente savedPaciente = pacienteRepository.save(paciente);
        return pacienteMapper.toResponse(savedPaciente);
    }

    @Override
    public PacienteResponse getPacienteById(Long id) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con id: " + id));
        return pacienteMapper.toResponse(paciente);
    }

    @Override
    public List<PacienteResponse> getAllPacientes() {
        return pacienteRepository.findAll().stream()
                .map(pacienteMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PacienteResponse getPacienteByDni(String dni) {
        Paciente paciente = pacienteRepository.findByDni(dni)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con dni: " + dni));
        return pacienteMapper.toResponse(paciente);
    }

    @Override
    public PacienteResponse updatePaciente(Long id, PacienteRequest pacienteRequest) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con id: " + id));

        if (pacienteRequest.dni() != null &&
                !pacienteRequest.dni().equals(paciente.getDni()) &&
                existsByDni(pacienteRequest.dni())) {
            throw new IllegalArgumentException("Ya existe un paciente con ese DNI");
        }

        if (pacienteRequest.email() != null &&
                !pacienteRequest.email().equals(paciente.getEmail()) &&
                existsByEmail(pacienteRequest.email())) {
            throw new IllegalArgumentException("Ya existe un paciente con ese email");
        }

        pacienteMapper.updateEntityFromRequest(pacienteRequest, paciente);
        Paciente updatedPaciente = pacienteRepository.save(paciente);
        return pacienteMapper.toResponse(updatedPaciente);
    }

    @Override
    public void deletePaciente(Long id) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con id: " + id));

        boolean tieneTurnosPendientes = paciente.getTurnos().stream()
                .anyMatch(turno -> turno.getEstado().name().equals("PENDIENTE"));

        if (tieneTurnosPendientes) {
            throw new IllegalStateException("No se puede eliminar el paciente porque tiene turnos pendientes");
        }

        pacienteRepository.delete(paciente);
    }

    @Override
    public boolean existsByDni(String dni) {
        return pacienteRepository.existsByDni(dni);
    }

    @Override
    public boolean existsByEmail(String email) {
        return pacienteRepository.existsByEmail(email);
    }
}
