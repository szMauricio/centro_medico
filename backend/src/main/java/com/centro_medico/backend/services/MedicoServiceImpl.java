package com.centro_medico.backend.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.centro_medico.backend.dtos.MedicoRequest;
import com.centro_medico.backend.dtos.MedicoResponse;
import com.centro_medico.backend.exceptions.BusinessException;
import com.centro_medico.backend.exceptions.ResourceNotFoundException;
import com.centro_medico.backend.mappers.MedicoMapper;
import com.centro_medico.backend.models.entities.Medico;
import com.centro_medico.backend.models.enums.Especialidad;
import com.centro_medico.backend.repositories.MedicoRepository;

@Service
public class MedicoServiceImpl implements MedicoService {
    private final MedicoRepository medicoRepository;
    private final MedicoMapper medicoMapper;

    public MedicoServiceImpl(MedicoRepository medicoRepository, MedicoMapper medicoMapper) {
        this.medicoRepository = medicoRepository;
        this.medicoMapper = medicoMapper;
    }

    @Override
    public MedicoResponse createMedico(MedicoRequest medicoRequest) {
        if (existsByEmail(medicoRequest.email())) {
            throw new BusinessException("El email ya está registrado");
        }

        Medico medico = medicoMapper.toEntity(medicoRequest);
        Medico savedMedico = medicoRepository.save(medico);
        return medicoMapper.toResponse(savedMedico);
    }

    @Override
    public MedicoResponse getMedicoById(Long id) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con id: " + id));
        return medicoMapper.toResponse(medico);
    }

    @Override
    public List<MedicoResponse> getAllMedicos() {
        return medicoRepository.findAll().stream().map(medicoMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<MedicoResponse> getMedicosByEspecialidad(String especialidad) {
        try {
            Especialidad especialidadEnum = Especialidad.valueOf(especialidad.toUpperCase());
            return medicoRepository.findByEspecialidad(especialidadEnum).stream()
                    .map(medicoMapper::toResponse)
                    .collect(Collectors.toList());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Especialidad no válida: " + especialidad);
        }
    }

    @Override
    public List<MedicoResponse> getMedicosActivos() {
        return medicoRepository.findByIsActiveTrue().stream()
                .map(medicoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MedicoResponse updateMedico(Long id, MedicoRequest medicoRequest) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con id:" + id));

        if (medicoRequest.email() != null &&
                !medicoRequest.email().equals(medico.getEmail()) &&
                existsByEmail(medicoRequest.email())) {
            throw new BusinessException("Ya existe un médico con ese email");
        }

        medicoMapper.updateEntityFromRequest(medicoRequest, medico);
        Medico updatedMedico = medicoRepository.save(medico);
        return medicoMapper.toResponse(updatedMedico);
    }

    @Override
    public void deleteMedico(Long id) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con id: " + id));

        boolean tieneTurnosPendientes = medico.getTurnos().stream()
                .anyMatch(turno -> turno.getEstado().name().equals("PENDIENTE"));

        if (tieneTurnosPendientes) {
            throw new IllegalStateException("No se puede eliminar el médico porque tiene turnos pendientes");
        }

        medicoRepository.delete(medico);
    }

    @Override
    public void activarMedico(Long id) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con id: " + id));
        medico.setIsActive(true);
        medicoRepository.save(medico);
    }

    @Override
    public void desactivarMedico(Long id) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con id: " + id));
        medico.setIsActive(false);
        medicoRepository.save(medico);
    }

    @Override
    public boolean existsByEmail(String email) {
        return medicoRepository.existsByEmail(email);
    }
}
