package com.centro_medico.backend.mappers;

import org.springframework.stereotype.Component;

import com.centro_medico.backend.dtos.MedicoResponse;
import com.centro_medico.backend.dtos.PacienteResponse;
import com.centro_medico.backend.dtos.TurnoRequest;
import com.centro_medico.backend.dtos.TurnoResponse;
import com.centro_medico.backend.models.entities.Medico;
import com.centro_medico.backend.models.entities.Paciente;
import com.centro_medico.backend.models.entities.Turno;
import com.centro_medico.backend.models.enums.EstadoTurno;

@Component
public class TurnoMapper {
    private final MedicoMapper medicoMapper;
    private final PacienteMapper pacienteMapper;

    public TurnoMapper(MedicoMapper medicoMapper, PacienteMapper pacienteMapper) {
        this.medicoMapper = medicoMapper;
        this.pacienteMapper = pacienteMapper;
    }

    public Turno toEntity(TurnoRequest request, Medico medico, Paciente paciente) {
        Turno turno = new Turno();
        turno.setFechaHora(request.fechaHora());
        turno.setMedico(medico);
        turno.setPaciente(paciente);
        turno.setObservaciones(request.observaciones());
        turno.setEstado(EstadoTurno.PENDIENTE);
        return turno;
    }

    public TurnoResponse toResponse(Turno turno) {
        MedicoResponse medicoResponse = medicoMapper.toResponse(turno.getMedico());
        PacienteResponse pacienteResponse = pacienteMapper.toResponse(turno.getPaciente());

        return new TurnoResponse(
                turno.getId(),
                turno.getFechaHora(),
                pacienteResponse,
                medicoResponse,
                turno.getEstado(),
                turno.getObservaciones());
    }

    public void updateEntityFromRequest(TurnoRequest request, Turno turno, Medico medico, Paciente paciente) {
        if (request.fechaHora() != null) {
            turno.setFechaHora(request.fechaHora());
        }
        if (medico != null) {
            turno.setMedico(medico);
        }
        if (paciente != null) {
            turno.setPaciente(paciente);
        }
        if (request.observaciones() != null) {
            turno.setObservaciones(request.observaciones());
        }
    }

    public void updateEstado(Turno turno, EstadoTurno nuevoEstado) {
        turno.setEstado(nuevoEstado);
    }
}
