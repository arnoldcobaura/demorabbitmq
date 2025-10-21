# Demo RabbitMQ con Spring Boot

Este proyecto es una demostración de la implementación de RabbitMQ con Spring Boot para la gestión de mensajes asíncronos. Incluye un productor y un consumidor de mensajes, así como una configuración para el manejo de reintentos en caso de errores.

## Requisitos previos

- Java 17
- Maven
- RabbitMQ (ejecutándose en localhost:5672)

## Estructura del proyecto

El proyecto está organizado de la siguiente manera:

- `RabbitConfig.java`: Configuración de las colas de RabbitMQ
- `Productor.java`: Controlador REST para enviar mensajes a la cola
- `Consumidor.java`: Componente que escucha y procesa los mensajes de la cola
- `ConsumidorServicios.java`: Clase de utilidad para mostrar mensajes procesados
- `DemoRabbitMq01Application.java`: Clase principal de la aplicación Spring Boot

## Configuración

La aplicación está configurada para conectarse a un servidor RabbitMQ local con las siguientes propiedades:

```properties
spring.rabbitmq.host=localhost
spring.rabbitmq.port=5672
spring.rabbitmq.username=guest
spring.rabbitmq.password=guest
server.port=8083
```

## Colas configuradas

El proyecto utiliza dos colas:

1. `buzon_magico`: Cola principal para el envío de mensajes
2. `buzon_magico_reintentos`: Cola para reintentos en caso de errores en el procesamiento

## Cómo ejecutar

1. Asegúrate de tener RabbitMQ ejecutándose en tu máquina local
2. Clona este repositorio
3. Ejecuta la aplicación con Maven:

```bash
./mvnw spring-boot:run
```

## Uso

Para enviar un mensaje a la cola, realiza una petición GET a la siguiente URL:

```
http://localhost:8083/enviar?mensaje=tu_mensaje
```

El mensaje será procesado por el consumidor y se mostrará en la consola. Si el mensaje contiene la palabra "error", se simulará un fallo y el mensaje será enviado a la cola de reintentos.

## Manejo de errores

El sistema está configurado para manejar errores durante el procesamiento de mensajes:

- Si un mensaje contiene la palabra "error", se generará una excepción
- Los mensajes con error se envían a la cola de reintentos
- La cola de reintentos tiene configurado un tiempo de vida (TTL) de 5 segundos
- Se permite un máximo de 3 reintentos para cada mensaje

## Tecnologías utilizadas

- Spring Boot 3.3.1
- Spring AMQP (RabbitMQ)
- Spring Web
