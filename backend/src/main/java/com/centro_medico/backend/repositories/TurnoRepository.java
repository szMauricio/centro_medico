package com.centro_medico.backend.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.centro_medico.backend.models.entities.Medico;
import com.centro_medico.backend.models.entities.Paciente;
import com.centro_medico.backend.models.entities.Turno;

@Repository
public interface TurnoRepository extends JpaRepository<Turno, Long> {
    List<Turno> findByMedico(Medico medico);

    List<Turno> findByPaciente(Paciente paciente);

    List<Turno> findByFechaHoraBetween(LocalDateTime desde, LocalDateTime hasta);

    List<Turno> findByMedicoAndFechaHoraBetween(Medico medico, LocalDateTime desde, LocalDateTime hasta);
}
