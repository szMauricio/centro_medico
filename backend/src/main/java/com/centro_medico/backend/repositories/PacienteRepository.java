package com.centro_medico.backend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.centro_medico.backend.models.entities.Paciente;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    Optional<Paciente> findByDni(String dni);

    Optional<Paciente> findByEmail(String email);

    boolean existsByDni(String dni);

    Optional<Paciente> findByUserId(Long userId);
}
