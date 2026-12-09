package com.example.bdget.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bdget.service.ProductorService;

@RestController
public class ProductorController {

    @Autowired
    private ProductorService producer;

    // Endpoint /send para enviar mensaje
    @PostMapping("/send")
    public String sendMessage(@RequestParam("message") String message) {
        producer.sendMessage(message);
        // Return debe tener Boleta en print
        return "Mensaje enviado: " + message;
    }

    // Endpoint /resumen
    @PostMapping("/resumen")
    public String enviarResumen(@RequestParam("compraId") Long compraId) {
        String resumen = producer.enviarResumen(compraId);
        return "Resumen enviado a la cola:\n" + resumen;
    }

}
