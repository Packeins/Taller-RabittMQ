package com.taller.camel;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class RutaConsumidora extends RouteBuilder {

    @Override
    public void configure() throws Exception {
        // La ruta consumidora: Lee el mensaje desde RabbitMQ y lo guarda en la carpeta output/
        from("spring-rabbitmq:default?queues=integracion.pedidos.creados&routingKey=integracion.pedidos.creados")
            .routeId("ruta-consumidora-rabbitmq")
            .log("3. Mensaje recibido desde RabbitMQ de la cola integracion.pedidos.creados")
            .log("Cuerpo del mensaje recibido: ${body}")
            
            // Guarda el archivo en la carpeta output
            .to("file:../output?fileName=pedido-procesado.json")
            
            .log("4. Mensaje guardado en la carpeta output como pedido-procesado.json");
    }
}
