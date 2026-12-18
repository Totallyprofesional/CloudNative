package com.example.bff.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    // Conexion con microservicio bdget (bdget.url en application.properties)
    @Bean
    public RestClient bdgetClient(@Value("${bdget.url}") String bdgetUrl) {
        return RestClient.builder().baseUrl(bdgetUrl).build();
    }
}