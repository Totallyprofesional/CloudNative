package com.example.bdget.service;

import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bdget.config.RabbitMQConfig;

@Service
public class ProductorService {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private CompraService compraService;

    // Envia mensajes a Queue de RabbitMQ
    public void sendMessage(String message) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, message);
    }

    // Envia resumen a Queue de Rabbit
    public String enviarResumen(Long compraId) {
        String resumen = compraService.construirResumen(compraId);
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, resumen);
        return resumen;
    }

    // Mensajes a Queue 1, con error a Queue 2
    public void enviarTicket(String contenido) {
        try {
            rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, contenido);
        } catch (AmqpException e) {
            rabbitTemplate.convertAndSend(RabbitMQConfig.ERROR_EXCHANGE, RabbitMQConfig.ERROR_ROUTING_KEY, contenido);
        }
    }
}
