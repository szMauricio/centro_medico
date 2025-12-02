package com.centro_medico.backend.dtos;

import com.centro_medico.backend.models.enums.Especialidad;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MedicoRequest(
                @NotBlank @Size(max = 50) String nombre,
                @NotBlank @Size(max = 50) String apellido,
                @NotNull Especialidad especialidad,
                @NotBlank @Email String email,
                String telefono) {

}
