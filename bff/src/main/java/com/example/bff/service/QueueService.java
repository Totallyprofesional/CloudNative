package com.example.bff.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.example.bff.config.RabbitMQConfig;

@Service
public class QueueService {

    private final RabbitTemplate rabbitTemplate;

    public QueueService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // Pone un mensaje en la cola 1
    public void publicar(String mensaje) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, mensaje);
    }

    // Consume un mensaje en cola 2
    public Object consumirError() {
        return rabbitTemplate.receiveAndConvert(RabbitMQConfig.ERROR_QUEUE);
    }
}