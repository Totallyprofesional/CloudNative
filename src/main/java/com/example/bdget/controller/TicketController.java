package com.example.bdget.controller;

import java.util.List;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.bdget.dto.EstadisticasResponse;
import com.example.bdget.dto.TicketRequest;
import com.example.bdget.dto.TicketResponse;
import com.example.bdget.dto.TicketUpdateRequest;
import com.example.bdget.model.Asset;
import com.example.bdget.service.TicketService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // Generar ticket
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketResponse generarTicket(@Valid @RequestBody TicketRequest request) {
        return ticketService.generarTicket(request);
    }

    // Subir ticket
    @PostMapping("/{id}/subir")
    public String subirTicket(@PathVariable Long id) {
        return ticketService.subirTicket(id);
    }

    // Descargar ticket
    @GetMapping("/{id}/descargar")
    public ResponseEntity<ByteArrayResource> descargarTicket(@PathVariable Long id) {
        byte[] data = ticketService.descargarTicket(id);
        String nombre = ticketService.obtenerNombreArchivo(id);
        return ResponseEntity.ok()
                .contentLength(data.length)
                .header("Content-Type", "application/octet-stream")
                .header("Content-Disposition", "attachment; filename=\"" + nombre + "\"")
                .body(new ByteArrayResource(data));
    }

    // Listar tickets por evento
    @GetMapping("/evento/{eventoId}")
    public List<Asset> ticketsPorEvento(@PathVariable Long eventoId) {
        return ticketService.ticketsPorEvento(eventoId);
    }

    // Listar tickets por usuario
    @GetMapping("/usuario/{usuario}")
    public List<Asset> ticketsPorUsuario(@PathVariable String usuario) {
        return ticketService.ticketsPorUsuario(usuario);
    }

    // Actualizar ticket
    @PutMapping("/{id}")  
    public TicketResponse actualizarTicket(@PathVariable Long id,
            @Valid @RequestBody TicketUpdateRequest request) {
        return ticketService.actualizarTicket(id, request);
    }

    // Eliminar ticket
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarTicket(@PathVariable Long id) {
        ticketService.eliminarTicket(id);
    }

    // Obtener estadisticas por evento
    @GetMapping("/evento/{eventoId}/estadisticas")
    public EstadisticasResponse estadisticasPorEvento(@PathVariable Long eventoId) {
        return ticketService.estadisticasPorEvento(eventoId);
    }
}