package com.centro_medico.backend.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.centro_medico.backend.dtos.TurnoRequest;
import com.centro_medico.backend.dtos.TurnoResponse;
import com.centro_medico.backend.exceptions.ResourceNotFoundException;
import com.centro_medico.backend.mappers.TurnoMapper;
import com.centro_medico.backend.models.entities.Medico;
import com.centro_medico.backend.models.entities.Paciente;
import com.centro_medico.backend.models.entities.Turno;
import com.centro_medico.backend.models.enums.EstadoTurno;
import com.centro_medico.backend.repositories.MedicoRepository;
import com.centro_medico.backend.repositories.PacienteRepository;
import com.centro_medico.backend.repositories.TurnoRepository;

@Service
public class TurnoServiceImpl implements TurnoService {
    private final TurnoRepository turnoRepository;
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;
    private final TurnoMapper turnoMapper;

    public TurnoServiceImpl(TurnoRepository turnoRepository,
            MedicoRepository medicoRepository,
            PacienteRepository pacienteRepository,
            TurnoMapper turnoMapper) {
        this.turnoRepository = turnoRepository;
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
        this.turnoMapper = turnoMapper;
    }

    @Override
    public TurnoResponse createTurno(TurnoRequest turnoRequest) {
        Medico medico = medicoRepository.findById(turnoRequest.medicoId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Médico no encontrado con id: " + turnoRequest.medicoId()));

        if (!medico.getIsActive()) {
            throw new IllegalArgumentException("El médico no está activo");
        }

        Paciente paciente = pacienteRepository.findById(turnoRequest.pacienteId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Paciente no encontrado con id:" + turnoRequest.pacienteId()));

        if (existsTurnoEnFechaHora(turnoRequest.medicoId(), turnoRequest.fechaHora())) {
            throw new IllegalArgumentException("El médico ya tiene un turno en esa fecha y hora");
        }

        if (turnoRequest.fechaHora().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("La fecha del turno debe ser futura");
        }

        int hora = turnoRequest.fechaHora().getHour();
        if (hora < 8 || hora > 18) {
            throw new IllegalArgumentException("Los turnos solo pueden ser entre las 8:00 y 18:00 horas");
        }

        String diaSemana = turnoRequest.fechaHora().getDayOfWeek().name();
        if (diaSemana.equals("SATURDAY") || diaSemana.equals("SUNDAY")) {
            throw new IllegalArgumentException("No se pueden agendar turnos los fines de semana");
        }

        Turno turno = turnoMapper.toEntity(turnoRequest, medico, paciente);
        Turno savedTurno = turnoRepository.save(turno);
        return turnoMapper.toResponse(savedTurno);
    }

    @Override
    public TurnoResponse getTurnoById(Long id) {
        Turno turno = turnoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Turno no encontrado con id: " + id));
        return turnoMapper.toResponse(turno);
    }

    @Override
    public List<TurnoResponse> getAllTurnos() {
        return turnoRepository.findAll().stream()
                .map(turnoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<TurnoResponse> getTurnosByPacienteId(Long pacienteId) {
        Paciente paciente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con id: " + pacienteId));

        return turnoRepository.findByPaciente(paciente).stream()
                .map(turnoMapper::toResponse)
                .sorted((t1, t2) -> t2.fechaHora().compareTo(t1.fechaHora()))
                .collect(Collectors.toList());
    }

    @Override
    public List<TurnoResponse> getTurnosByMedicoId(Long medicoId) {
        Medico medico = medicoRepository.findById(medicoId)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con id: " + medicoId));

        return turnoRepository.findByMedico(medico).stream()
                .map(turnoMapper::toResponse)
                .sorted((t1, t2) -> t2.fechaHora().compareTo(t1.fechaHora()))
                .collect(Collectors.toList());
    }

    @Override
    public List<TurnoResponse> getTurnosByEstado(EstadoTurno estado) {
        return turnoRepository.findByEstado(estado).stream()
                .map(turnoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<TurnoResponse> getTurnosEntreFechas(LocalDateTime inicio, LocalDateTime fin) {
        return turnoRepository.findByFechaHoraBetween(inicio, fin).stream()
                .map(turnoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<TurnoResponse> getTurnosProximos() {
        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime finSemana = ahora.plusDays(7);

        return turnoRepository.findTurnosProximos(ahora, finSemana).stream()
                .map(turnoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TurnoResponse updateTurno(Long id, TurnoRequest turnoRequest) {
        Turno turno = turnoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Turno no encontrado con id: " + id));

        Medico medico = turno.getMedico();
        if (turnoRequest.medicoId() != null && !turnoRequest.medicoId().equals(turno.getMedico().getId())) {
            medico = medicoRepository.findById(turnoRequest.medicoId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Médico no encontrado con id: " + turnoRequest.medicoId()));

            // Validar disponibilidad del nuevo médico
            LocalDateTime fechaHora = turnoRequest.fechaHora() != null ? turnoRequest.fechaHora()
                    : turno.getFechaHora();
            if (existsTurnoEnFechaHora(turnoRequest.medicoId(), fechaHora)) {
                throw new IllegalArgumentException("El médico ya tiene un turno en esa fecha y hora");
            }
        }

        Paciente paciente = turno.getPaciente();
        if (turnoRequest.pacienteId() != null && !turnoRequest.pacienteId().equals(turno.getPaciente().getId())) {
            paciente = pacienteRepository.findById(turnoRequest.pacienteId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Paciente no encontrado con id: " + turnoRequest.pacienteId()));
        }

        turnoMapper.updateEntityFromRequest(turnoRequest, turno, medico, paciente);
        Turno updatedTurno = turnoRepository.save(turno);
        return turnoMapper.toResponse(updatedTurno);
    }

    @Override
    public TurnoResponse updateEstadoTurno(Long id, EstadoTurno nuevoEstado) {
        Turno turno = turnoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Turno no encontrado con id: " + id));

        EstadoTurno estadoActual = turno.getEstado();

        if (estadoActual == EstadoTurno.COMPLETADO || estadoActual == EstadoTurno.CANCELADO) {
            throw new IllegalArgumentException("Un turno " + estadoActual + " no puede cambiar de estado");
        }

        if (nuevoEstado == EstadoTurno.COMPLETADO && turno.getFechaHora().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("No se puede completar un turno futuro");
        }

        turnoMapper.updateEstado(turno, nuevoEstado);
        Turno updatedTurno = turnoRepository.save(turno);
        return turnoMapper.toResponse(updatedTurno);
    }

    @Override
    public void deleteTurno(Long id) {
        Turno turno = turnoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Turno no encontrado con id: " + id));

        if (turno.getEstado() != EstadoTurno.PENDIENTE) {
            throw new IllegalArgumentException("Solo se pueden eliminar turnos pendientes");
        }

        if (turno.getFechaHora().minusHours(24).isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("No se pueden cancelar turnos con menos de 24 horas de anticipación");
        }

        turnoRepository.delete(turno);
    }

    @Override
    public boolean existsTurnoEnFechaHora(Long medicoId, LocalDateTime fechaHora) {
        Medico medico = medicoRepository.findById(medicoId)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con id: " + medicoId));

        return turnoRepository.existsByMedicoAndFechaHora(medico, fechaHora);
    }

    @Override
    public boolean isMedicoDisponible(Long medicoId, LocalDateTime fechaHora) {
        Medico medico = medicoRepository.findById(medicoId)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con id: " + medicoId));

        if (!medico.getIsActive()) {
            return false;
        }

        int hora = fechaHora.getHour();
        if (hora < 8 || hora > 18) {
            return false;
        }

        String diaSemana = fechaHora.getDayOfWeek().name();
        if (diaSemana.equals("SATURDAY") || diaSemana.equals("SUNDAY")) {
            return false;
        }

        return !turnoRepository.existsByMedicoAndFechaHora(medico, fechaHora);
    }

    @Override
    public Long countTurnosByEstado(EstadoTurno estado) {
        return turnoRepository.countByEstado(estado);
    }
}
