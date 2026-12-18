package com.example.bff.service;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class BdgetService {

    private final RestClient bdgetClient;

    public BdgetService(RestClient bdgetClient) {
        this.bdgetClient = bdgetClient;
    }

    // Llama a bdget, crea ticket y agrega a cola 1
    public String crearTicket(String authorization, String body) {
        return bdgetClient.post()
                .uri("/tickets")
                .header(HttpHeaders.AUTHORIZATION, authorization)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(String.class);
    }

    // Lista los resúmenes guardados 
    public String listarResumenes(String authorization) {
        return bdgetClient.get()
                .uri("/resumenes")
                .header(HttpHeaders.AUTHORIZATION, authorization)
                .retrieve()
                .body(String.class);
    }

    // Descarga ticket con bdget
    public byte[] descargarTicket(String authorization, Long id) {
        return bdgetClient.get()
                .uri("/tickets/{id}/descargar", id)
                .header(HttpHeaders.AUTHORIZATION, authorization)
                .retrieve()
                .body(byte[].class);
    }
}