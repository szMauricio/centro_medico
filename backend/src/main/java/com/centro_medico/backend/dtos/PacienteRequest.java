package com.centro_medico.backend.dtos;

import java.time.LocalDate;

import com.centro_medico.backend.models.enums.Sexo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

public record PacienteRequest(
        @NotBlank @Size(min = 7, max = 10) String dni,
        @NotBlank @Size(max = 20) String nombre,
        @NotBlank @Size(max = 50) String apellido,
        @NotNull Sexo sexo,
        @NotNull @Past LocalDate fechaNacimiento,
        String direccion,
        String email,
        String telefono) {

}
