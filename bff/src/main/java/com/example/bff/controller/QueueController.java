package com.example.bff.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bff.service.QueueService;

@RestController
@RequestMapping("/bff")
public class QueueController {

    private final QueueService queueService;

    public QueueController(QueueService queueService) {
        this.queueService = queueService;
    }

    // Publica mensaje en la cola 1
    @PostMapping("/mensajes")
    public Map<String, String> publicar(@RequestParam("message") String message) {
        queueService.publicar(message);
        return Map.of("estado", "Mensaje enviado a la cola 1", "mensaje", message);
    }

    // Obtener lista de errores
    @GetMapping("/errores")
    public ResponseEntity<Map<String, Object>> consumirError() {
        Object mensaje = queueService.consumirError();
        if (mensaje == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(Map.of("estado", "Mensaje consumido de la cola 2", "mensaje", mensaje));
    }
}