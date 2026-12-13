package com.example.bdget.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bdget.config.RabbitMQConfig;
import com.example.bdget.model.ResumenCompra;
import com.example.bdget.repository.ResumenCompraRepository;

@Service
public class ConsumidorService {

    @Autowired
    private ResumenCompraRepository resumenCompraRepository;

    // Lee y guarda mensajes en tabla RESUMEN_COMPRA
    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receiveMessage(String message) {
        // Manda fallo a queue de errores
        if (message.contains("Usuario: error")) {
            throw new RuntimeException("Ticket fallido se envía a queue de errores");
        }
        System.out.println("Mensaje recibido: " + message);

        ResumenCompra resumen = new ResumenCompra();
        resumen.setContenido(message);
        resumen.setFecha(LocalDateTime.now());
        resumenCompraRepository.save(resumen);
    }

    // Devuelve lista de resumenes
    public List<ResumenCompra> listarResumenes() {
        return resumenCompraRepository.findAll();
    }
}