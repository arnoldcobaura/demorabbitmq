package com.empresa.demo;


import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import com.rabbitmq.client.Channel;

import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class Consumidor {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @RabbitListener(queues = RabbitConfig.NOMBRE_COLA)
    public void recibirMensaje(String mensaje, @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag, Channel channel) {
        try {
            // Procesamiento del mensaje
            System.out.println("Mensaje recibido de la cola principal: " + mensaje);
            if (mensaje.contains("error")) {
                // Simular un error en el procesamiento
                throw new RuntimeException("Error en el procesamiento del mensaje");
            }
            System.out.println("Procesamiento del mensaje exitoso");
            ConsumidorServicios.mostrarMensaje(mensaje);

            // Confirmar el procesamiento del mensaje
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            System.out.println("Procesamiento del mensaje fallido, reenviando a la cola de reintentos.");
            rabbitTemplate.convertAndSend(RabbitConfig.COLA_REINTENTOS, mensaje);
        }
    }
}
