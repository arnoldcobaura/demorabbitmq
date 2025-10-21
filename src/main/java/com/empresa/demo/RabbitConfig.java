package com.empresa.demo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String NOMBRE_COLA = "buzon_magico";
    public static final String COLA_REINTENTOS = "buzon_magico_reintentos";

    @Bean
    public Queue queue() {
        return new Queue(NOMBRE_COLA, false);
    }

    @Bean
    public Queue reintentosQueue() {
        Map<String, Object> arguments = new HashMap<>();
        arguments.put("x-dead-letter-exchange", "");
        arguments.put("x-dead-letter-routing-key", COLA_REINTENTOS);
        arguments.put("x-message-ttl", 5000); // Tiempo de vida del mensaje en la cola principal (5 segundos)
        arguments.put("x-max-retries", 3); // Número máximo de reintentos

        return new Queue(COLA_REINTENTOS, false, false, false, arguments);
    }
}
