package com.centro_medico.backend.controllers;

import java.util.List;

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
import org.springframework.web.bind.annotation.RestController;

import com.centro_medico.backend.dtos.MedicoRequest;
import com.centro_medico.backend.dtos.MedicoResponse;
import com.centro_medico.backend.services.MedicoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/medicos")
public class MedicoController {
    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @PostMapping
    public ResponseEntity<MedicoResponse> createMedico(
            @Valid @RequestBody MedicoRequest request) {
        MedicoResponse response = medicoService.createMedico(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicoResponse> getMedicoById(@PathVariable Long id) {
        MedicoResponse medicoResponse = medicoService.getMedicoById(id);
        return ResponseEntity.ok(medicoResponse);
    }

    @GetMapping
    public ResponseEntity<List<MedicoResponse>> getAllMedicos() {
        List<MedicoResponse> medicos = medicoService.getAllMedicos();
        return ResponseEntity.ok(medicos);
    }

    @GetMapping("/especialidad/{especialidad}")
    public ResponseEntity<List<MedicoResponse>> getMedicosByEspecialidad(
            @PathVariable String especialidad) {

        List<MedicoResponse> medicos = medicoService.getMedicosByEspecialidad(especialidad);
        return ResponseEntity.ok(medicos);
    }

    @GetMapping("/activos")
    public ResponseEntity<List<MedicoResponse>> getMedicosActivos() {
        List<MedicoResponse> medicos = medicoService.getMedicosActivos();
        return ResponseEntity.ok(medicos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicoResponse> updateMedico(
            @PathVariable Long id,
            @Valid @RequestBody MedicoRequest medicoRequest) {

        MedicoResponse medicoResponse = medicoService.updateMedico(id, medicoRequest);
        return ResponseEntity.ok(medicoResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedico(@PathVariable Long id) {
        medicoService.deleteMedico(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/activar")
    public ResponseEntity<Void> activarMedico(@PathVariable Long id) {
        medicoService.activarMedico(id);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Void> desactivarMedico(@PathVariable Long id) {
        medicoService.desactivarMedico(id);
        return ResponseEntity.ok().build();
    }
}
