package com.example.bdget.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Conecta app con config de application.properties 
@Configuration
public class RabbitMQConfig {

    // Atributos para mensajes
    public static final String QUEUE = "QueueTest";
    public static final String EXCHANGE = "ExchangeTest";
    public static final String ROUTING_KEY = "keyTest";

    // Atributos para errores
    public static final String ERROR_QUEUE = "QueueError";
    public static final String ERROR_EXCHANGE = "ExchangeError";
    public static final String ERROR_ROUTING_KEY = "keyError";

    // Queue 1, con desvío de errores añadidos
    @Bean
    public Queue queue() {
        return QueueBuilder.durable(QUEUE)
                // Mensajes rechazados
                .withArgument("x-dead-letter-exchange", ERROR_EXCHANGE)
                // Key de errores
                .withArgument("x-dead-letter-routing-key", ERROR_ROUTING_KEY)
                .build();
    }

    // Devuelve exchange de cola 1
    @Bean
    public DirectExchange exchange() {
        return new DirectExchange(EXCHANGE);
    }

    // Enlaza cola 1 al exchange 
    @Bean
    public Binding binding() {
        return BindingBuilder.bind(queue()).to(exchange()).with(ROUTING_KEY);
    }

    // Cola durable de errores 
    @Bean
    public Queue errorQueue() {
        return QueueBuilder.durable(ERROR_QUEUE).build();
    }

    // Devuelve exchange de cola errores
    @Bean
    public DirectExchange errorExchange() {
        return new DirectExchange(ERROR_EXCHANGE);
    }

    // Enlaza cola a exchange de errores
    @Bean
    public Binding errorBinding() {
        return BindingBuilder.bind(errorQueue()).to(errorExchange()).with(ERROR_ROUTING_KEY);
    }

    // Conversor a JSON ida y vuelta
    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
