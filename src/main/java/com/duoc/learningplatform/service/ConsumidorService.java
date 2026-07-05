package com.duoc.learningplatform.service;

import com.duoc.learningplatform.dto.ResumenInscripcionMensaje;
import com.duoc.learningplatform.model.ResumenInscripcion;
import com.duoc.learningplatform.repository.ResumenInscripcionRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConsumidorService {

    private final ResumenInscripcionRepository resumenInscripcionRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @RabbitListener(queues = "inscripcionQueue")
    public void receiveMessage(String message) {
        try {
            ResumenInscripcionMensaje mensaje = objectMapper.readValue(message, ResumenInscripcionMensaje.class);

            ResumenInscripcion resumen = new ResumenInscripcion();
            resumen.setInscripcionId(mensaje.getInscripcionId());
            resumen.setContenido(mensaje.getContenido());

            resumenInscripcionRepository.save(resumen);

            System.out.println("Resumen guardado en BD para inscripción #" + mensaje.getInscripcionId());
        } catch (Exception e) {
            System.err.println("Error al procesar mensaje: " + e.getMessage());
        }
    }
}