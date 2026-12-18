package com.example.bff.config;

import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // Cola 1: tickets
    public static final String EXCHANGE = "ExchangeTest";
    public static final String ROUTING_KEY = "keyTest";

    // Cola 2: mensajes con error
    public static final String ERROR_QUEUE = "QueueError";

    // Conversor JSON
    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}