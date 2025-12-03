package com.centro_medico.backend.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.centro_medico.backend.dtos.TurnoRequest;
import com.centro_medico.backend.dtos.TurnoResponse;
import com.centro_medico.backend.models.enums.EstadoTurno;
import com.centro_medico.backend.services.TurnoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/turnos")
public class TurnoController {
    private final TurnoService turnoService;

    public TurnoController(TurnoService turnoService) {
        this.turnoService = turnoService;
    }

    @PostMapping
    public ResponseEntity<TurnoResponse> createTurno(@Valid @RequestBody TurnoRequest turnoRequest) {
        TurnoResponse turnoResponse = turnoService.createTurno(turnoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(turnoResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TurnoResponse> getTurnoById(@PathVariable Long id) {
        TurnoResponse turnoResponse = turnoService.getTurnoById(id);
        return ResponseEntity.ok(turnoResponse);
    }

    @GetMapping
    public ResponseEntity<List<TurnoResponse>> getAllTurnos() {
        List<TurnoResponse> turnos = turnoService.getAllTurnos();
        return ResponseEntity.ok(turnos);
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<TurnoResponse>> getTurnosByPaciente(@PathVariable Long pacienteId) {
        List<TurnoResponse> turnos = turnoService.getTurnosByPacienteId(pacienteId);
        return ResponseEntity.ok(turnos);
    }

    @GetMapping("/medico/{medicoId}")
    public ResponseEntity<List<TurnoResponse>> getTurnosByMedico(@PathVariable Long medicoId) {
        List<TurnoResponse> turnos = turnoService.getTurnosByMedicoId(medicoId);
        return ResponseEntity.ok(turnos);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<TurnoResponse>> getTurnosByEstado(@PathVariable EstadoTurno estado) {
        List<TurnoResponse> turnos = turnoService.getTurnosByEstado(estado);
        return ResponseEntity.ok(turnos);
    }

    @GetMapping("/proximos")
    public ResponseEntity<List<TurnoResponse>> getTurnosProximos() {
        List<TurnoResponse> turnos = turnoService.getTurnosProximos();
        return ResponseEntity.ok(turnos);
    }

    @GetMapping("/disponibilidad")
    public ResponseEntity<Boolean> checkMedicoDisponible(
            @RequestParam Long medicoId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaHora) {

        boolean disponible = turnoService.isMedicoDisponible(medicoId, fechaHora);
        return ResponseEntity.ok(disponible);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TurnoResponse> updateTurno(
            @PathVariable Long id,
            @Valid @RequestBody TurnoRequest turnoRequest) {

        TurnoResponse turnoResponse = turnoService.updateTurno(id, turnoRequest);
        return ResponseEntity.ok(turnoResponse);
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<TurnoResponse> updateEstadoTurno(
            @PathVariable Long id,
            @RequestParam EstadoTurno nuevoEstado) {

        TurnoResponse turnoResponse = turnoService.updateEstadoTurno(id, nuevoEstado);
        return ResponseEntity.ok(turnoResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTurno(@PathVariable Long id) {
        turnoService.deleteTurno(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/estadisticas/contar")
    public ResponseEntity<Long> countTurnosByEstado(@RequestParam EstadoTurno estado) {
        Long count = turnoService.countTurnosByEstado(estado);
        return ResponseEntity.ok(count);
    }
}
