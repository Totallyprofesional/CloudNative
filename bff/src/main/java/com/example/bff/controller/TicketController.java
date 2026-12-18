package com.example.bff.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bff.service.BdgetService;

@RestController
@RequestMapping("/bff")
public class TicketController {

    private final BdgetService bdgetService;

    public TicketController(BdgetService bdgetService) {
        this.bdgetService = bdgetService;
    }

    // Crea ticket en bdget (publica a cola 1)
    @PostMapping("/tickets")
    public ResponseEntity<String> crearTicket(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorization,
            @RequestBody String body) {
        String respuesta = bdgetService.crearTicket(authorization, body);
        return ResponseEntity.status(HttpStatus.CREATED)
                .contentType(MediaType.APPLICATION_JSON)
                .body(respuesta);
    }

    // Obtener lista de resúmenes 
    @GetMapping("/resumenes")
    public ResponseEntity<String> listarResumenes(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(bdgetService.listarResumenes(authorization));
    }

    // Descarga ticket desde S3 
    @GetMapping("/tickets/{id}/descargar")
    public ResponseEntity<byte[]> descargarTicket(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorization,
            @PathVariable Long id) {
        byte[] data = bdgetService.descargarTicket(authorization, id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"ticket" + id + ".txt\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(data);
    }
}