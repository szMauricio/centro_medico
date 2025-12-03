package com.centro_medico.backend.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.centro_medico.backend.dtos.PacienteRequest;
import com.centro_medico.backend.dtos.PacienteResponse;
import com.centro_medico.backend.services.PacienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {
    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @PostMapping
    public ResponseEntity<PacienteResponse> createPaciente(
            @Valid @RequestBody PacienteRequest pacienteRequest) {

        PacienteResponse pacienteResponse = pacienteService.createPaciente(pacienteRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(pacienteResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PacienteResponse> getPacienteById(@PathVariable Long id) {
        PacienteResponse pacienteResponse = pacienteService.getPacienteById(id);
        return ResponseEntity.ok(pacienteResponse);
    }

    @GetMapping
    public ResponseEntity<List<PacienteResponse>> getAllPacientes() {
        List<PacienteResponse> pacientes = pacienteService.getAllPacientes();
        return ResponseEntity.ok(pacientes);
    }

    @GetMapping("/dni/{dni}")
    public ResponseEntity<PacienteResponse> getPacienteByDni(@PathVariable String dni) {
        PacienteResponse pacienteResponse = pacienteService.getPacienteByDni(dni);
        return ResponseEntity.ok(pacienteResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PacienteResponse> updatePaciente(
            @PathVariable Long id,
            @Valid @RequestBody PacienteRequest pacienteRequest) {

        PacienteResponse pacienteResponse = pacienteService.updatePaciente(id, pacienteRequest);
        return ResponseEntity.ok(pacienteResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePaciente(@PathVariable Long id) {
        pacienteService.deletePaciente(id);
        return ResponseEntity.noContent().build();
    }
}
