package com.empresa.demo;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Productor {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @GetMapping("/enviar")
    public String enviar(@RequestParam String mensaje) {
        rabbitTemplate.convertAndSend(RabbitConfig.NOMBRE_COLA, mensaje);
        return "Mensaje enviado a la cola principal: " + mensaje;
    }
}
