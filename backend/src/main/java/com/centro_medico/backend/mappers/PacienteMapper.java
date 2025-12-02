package com.centro_medico.backend.mappers;

import org.springframework.stereotype.Component;

import com.centro_medico.backend.dtos.PacienteRequest;
import com.centro_medico.backend.dtos.PacienteResponse;
import com.centro_medico.backend.models.entities.Paciente;

@Component
public class PacienteMapper {
    public Paciente toEntity(PacienteRequest request) {
        Paciente paciente = new Paciente();
        paciente.setDni(request.dni());
        paciente.setNombre(request.nombre());
        paciente.setApellido(request.apellido());
        paciente.setSexo(request.sexo());
        paciente.setFechaNacimiento(request.fechaNacimiento());
        paciente.setDireccion(request.direccion());
        paciente.setEmail(request.email());
        paciente.setTelefono(request.telefono());
        return paciente;
    }

    public PacienteResponse toResponse(Paciente paciente) {
        return new PacienteResponse(
                paciente.getId(),
                paciente.getDni(),
                paciente.getNombre(),
                paciente.getApellido(),
                paciente.getSexo(),
                paciente.getFechaNacimiento());
    }

    public void updateEntityFromRequest(PacienteRequest request, Paciente paciente) {
        if (request.dni() != null) {
            paciente.setDni(request.dni());
        }
        if (request.nombre() != null) {
            paciente.setNombre(request.nombre());
        }
        if (request.apellido() != null) {
            paciente.setApellido(request.apellido());
        }
        if (request.sexo() != null) {
            paciente.setSexo(request.sexo());
        }
        if (request.fechaNacimiento() != null) {
            paciente.setFechaNacimiento(request.fechaNacimiento());
        }
    }
}
