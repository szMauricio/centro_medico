package com.centro_medico.backend.dtos;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

public record TurnoRequest(
                @NotNull @Future LocalDateTime fechaHora,
                @NotNull Long pacienteId,
                @NotNull Long medicoId,
                String observaciones) {

}
