package com.centro_medico.backend.dtos;

import com.centro_medico.backend.models.enums.Especialidad;

public record MedicoResponse(
        Long id,
        String nombre,
        String apellido,
        Especialidad especialidad) {
}
