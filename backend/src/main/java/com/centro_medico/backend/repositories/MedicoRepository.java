package com.centro_medico.backend.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.centro_medico.backend.models.entities.Medico;
import com.centro_medico.backend.models.enums.Especialidad;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {
    List<Medico> findByEspecialidad(Especialidad especialidad);

    Optional<Medico> findByEmail(String email);

    List<Medico> findByIsActiveTrue();

    Optional<Medico> findByUserId(Long userId);
}
