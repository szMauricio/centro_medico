package com.centro_medico.backend.dtos;

import java.time.LocalDate;

import com.centro_medico.backend.models.enums.Sexo;

public record PacienteResponse(
        Long id,
        String dni,
        String nombre,
        String apellido,
        Sexo sexo,
        LocalDate fechaNacimiento) {

}
