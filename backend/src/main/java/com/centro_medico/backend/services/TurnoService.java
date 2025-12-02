package com.centro_medico.backend.services;

import java.time.LocalDateTime;
import java.util.List;

import com.centro_medico.backend.dtos.TurnoRequest;
import com.centro_medico.backend.dtos.TurnoResponse;
import com.centro_medico.backend.models.enums.EstadoTurno;

public interface TurnoService {
    TurnoResponse createTurno(TurnoRequest turnoRequest);

    TurnoResponse getTurnoById(Long id);

    List<TurnoResponse> getAllTurnos();

    List<TurnoResponse> getTurnosByPacienteId(Long pacienteId);

    List<TurnoResponse> getTurnosByMedicoId(Long medicoId);

    List<TurnoResponse> getTurnosByEstado(EstadoTurno estado);

    List<TurnoResponse> getTurnosEntreFechas(LocalDateTime inicio, LocalDateTime fin);

    List<TurnoResponse> getTurnosProximos();

    TurnoResponse updateTurno(Long id, TurnoRequest turnoRequest);

    TurnoResponse updateEstadoTurno(Long id, EstadoTurno nuevoEstado);

    void deleteTurno(Long id);

    boolean existsTurnoEnFechaHora(Long medicoId, LocalDateTime fechaHora);

    boolean isMedicoDisponible(Long medicoId, LocalDateTime fechaHora);

    Long countTurnosByEstado(EstadoTurno estado);

}
