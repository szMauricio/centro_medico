package com.centro_medico.backend.services;

import java.util.List;

import com.centro_medico.backend.dtos.MedicoRequest;
import com.centro_medico.backend.dtos.MedicoResponse;

public interface MedicoService {
    MedicoResponse createMedico(MedicoRequest medicoRequest);

    MedicoResponse getMedicoById(Long id);

    List<MedicoResponse> getAllMedicos();

    List<MedicoResponse> getMedicosByEspecialidad(String especialidad);

    List<MedicoResponse> getMedicosActivos();

    MedicoResponse updateMedico(Long id, MedicoRequest medicoRequest);

    void deleteMedico(Long id);

    void activarMedico(Long id);

    void desactivarMedico(Long id);

    boolean existsByEmail(String email);
}
