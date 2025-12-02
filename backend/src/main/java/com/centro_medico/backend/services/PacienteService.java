package com.centro_medico.backend.services;

import java.util.List;

import com.centro_medico.backend.dtos.PacienteRequest;
import com.centro_medico.backend.dtos.PacienteResponse;

public interface PacienteService {
    PacienteResponse createPaciente(PacienteRequest pacienteRequest);

    PacienteResponse getPacienteById(Long id);

    List<PacienteResponse> getAllPacientes();

    PacienteResponse getPacienteByDni(String dni);

    PacienteResponse updatePaciente(Long id, PacienteRequest pacienteRequest);

    void deletePaciente(Long id);

    boolean existsByDni(String dni);

    boolean existsByEmail(String email);
}
