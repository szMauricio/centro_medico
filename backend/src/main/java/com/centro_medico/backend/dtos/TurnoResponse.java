package com.centro_medico.backend.dtos;

import java.time.LocalDateTime;

import com.centro_medico.backend.models.enums.EstadoTurno;

public record TurnoResponse(
        Long id,
        LocalDateTime fechaHora,
        PacienteResponse paciente,
        MedicoResponse medico,
        EstadoTurno estado,
        String observaciones) {

}
