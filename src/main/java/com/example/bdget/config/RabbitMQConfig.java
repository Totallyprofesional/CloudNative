package com.example.bdget.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Conecta app con config de application.properties 
@Configuration
public class RabbitMQConfig {

    public static final String QUEUE = "QueueTest";
    public static final String EXCHANGE = "ExchangeTest";
    public static final String ROUTING_KEY = "keyTest";

    @Bean
    public Queue queue() {
        return new Queue("QUEUE", true);
    }
}
