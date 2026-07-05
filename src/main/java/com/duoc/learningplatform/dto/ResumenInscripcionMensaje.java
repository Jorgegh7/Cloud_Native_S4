package com.duoc.learningplatform.dto;

import java.io.Serializable;

public class ResumenInscripcionMensaje implements Serializable {

    private Long inscripcionId;
    private String contenido;

    public ResumenInscripcionMensaje() {}

    public ResumenInscripcionMensaje(Long inscripcionId, String contenido) {
        this.inscripcionId = inscripcionId;
        this.contenido = contenido;
    }

    public Long getInscripcionId() { return inscripcionId; }
    public void setInscripcionId(Long inscripcionId) { this.inscripcionId = inscripcionId; }
    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }
}