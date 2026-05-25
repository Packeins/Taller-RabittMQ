package com.taller.camel;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class RutaProductora extends RouteBuilder {

    @Override
    public void configure() throws Exception {
        // La ruta productora: Lee el archivo y envía el contenido a RabbitMQ
        from("file:../input?noop=true")
            .routeId("ruta-productora-json")
            .log("1. Leyendo archivo JSON de entrada: ${file:name}")
            .log("Contenido del archivo: ${body}")
            
            // Envía a RabbitMQ (usando el componente spring-rabbitmq)
            // queue: integracion.pedidos.creados
            // routingKey: integracion.pedidos.creados
            .to("spring-rabbitmq:default?queues=integracion.pedidos.creados&routingKey=integracion.pedidos.creados")
            
            .log("2. Mensaje enviado a RabbitMQ exitosamente con ID de archivo: ${file:name}");
    }
}
