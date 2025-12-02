package com.centro_medico.backend.mappers;

import org.springframework.stereotype.Component;

import com.centro_medico.backend.dtos.MedicoRequest;
import com.centro_medico.backend.dtos.MedicoResponse;
import com.centro_medico.backend.models.entities.Medico;

@Component
public class MedicoMapper {
    public Medico toEntity(MedicoRequest request) {
        Medico medico = new Medico();
        medico.setNombre(request.nombre());
        medico.setApellido(request.apellido());
        medico.setEspecialidad(request.especialidad());
        medico.setIsActive(true);
        return medico;
    }

    public MedicoResponse toResponse(Medico medico) {
        return new MedicoResponse(
                medico.getId(),
                medico.getNombre(),
                medico.getApellido(),
                medico.getEspecialidad());
    }

    public void updateEntityFromRequest(MedicoRequest request, Medico medico) {
        if (request.nombre() != null) {
            medico.setNombre(request.nombre());
        }
        if (request.apellido() != null) {
            medico.setApellido(request.apellido());
        }
        if (request.especialidad() != null) {
            medico.setEspecialidad(request.especialidad());
        }
    }
}
