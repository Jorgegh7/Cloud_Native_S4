package com.duoc.learningplatform.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "resumenes_inscripcion")
@Getter
@Setter
@NoArgsConstructor
public class ResumenInscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long inscripcionId;

    @Column(nullable = false, columnDefinition = "CLOB")
    private String contenido;

    @Column(nullable = false)
    private Date fechaGuardado;

    @PrePersist
    public void prePersist() {
        this.fechaGuardado = new Date();
    }
}