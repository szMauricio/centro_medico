package com.centro_medico.backend.repositories;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.centro_medico.backend.models.entities.Medico;
import com.centro_medico.backend.models.entities.Paciente;
import com.centro_medico.backend.models.entities.Turno;
import com.centro_medico.backend.models.enums.EstadoTurno;

@Repository
public interface TurnoRepository extends JpaRepository<Turno, Long> {
    List<Turno> findByMedico(Medico medico);

    List<Turno> findByPaciente(Paciente paciente);

    List<Turno> findByFechaHoraBetween(LocalDateTime desde, LocalDateTime hasta);

    List<Turno> findByMedicoAndFechaHoraBetween(Medico medico, LocalDateTime desde, LocalDateTime hasta);

    List<Turno> findByEstado(EstadoTurno estado);

    @Query("SELECT t FROM Turno t WHERE DATE(t.fechaHora) = :fecha")
    List<Turno> findByFecha(@Param("fecha") LocalDate fecha);

    @Query("SELECT t FROM Turno t WHERE t.medico = :medico AND DATE(t.fechaHora) = :fecha")
    List<Turno> findByMedicoAndFecha(@Param("medico") Medico medico, @Param("fecha") LocalDate fecha);

    @Query("SELECT t FROM Turno t WHERE t.fechaHora BETWEEN :now AND :finSemana ORDER BY t.fechaHora ASC")
    List<Turno> findTurnosProximos(@Param("now") LocalDateTime now, @Param("finSemana") LocalDateTime finSemana);

    boolean existsByMedicoAndFechaHora(Medico medico, LocalDateTime fechaHora);

    long countByEstado(EstadoTurno estado);
}
