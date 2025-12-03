package com.centro_medico.backend.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> healthCheck() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Centro Médico API");
        response.put("timestamp", java.time.LocalDateTime.now().toString());
        return response;
    }

    @GetMapping("/")
    public Map<String, String> home() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Bienvenido a la API del Centro Médico");
        response.put("version", "1.0.0");
        response.put("endpoints", "/api/medicos, /api/pacientes, /api/turnos");
        response.put("documentation", "Disponible en /swagger-ui.html (si se agrega SpringDoc)");
        return response;
    }
}
