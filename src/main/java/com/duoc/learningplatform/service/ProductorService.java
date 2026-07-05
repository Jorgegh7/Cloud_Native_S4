package com.duoc.learningplatform.service;

import com.duoc.learningplatform.dto.ResumenInscripcionMensaje;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductorService {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    // Metodo de prueba
    public void sendMessage(String message) {
        rabbitTemplate.convertAndSend("inscripcionQueue", message);
    }

    public void enviarResumen(Long inscripcionId, String contenido) {
        try {
            ResumenInscripcionMensaje mensaje = new ResumenInscripcionMensaje(inscripcionId, contenido);
            String json = objectMapper.writeValueAsString(mensaje);
            rabbitTemplate.convertAndSend("inscripcionQueue", json);
        } catch (Exception e) {
            throw new RuntimeException("Error al enviar resumen a la cola", e);
        }
    }
}