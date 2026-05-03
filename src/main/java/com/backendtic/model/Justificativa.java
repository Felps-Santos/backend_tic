package com.backendtic.model;

import java.time.LocalDate;

public class Justificativa {

    private Long id;
    private String motivo;
    private LocalDate dataJustificativa;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public LocalDate getDataJustificativa() {
        return dataJustificativa;
    }

    public void setDataJustificativa(LocalDate dataJustificativa) {
        this.dataJustificativa = dataJustificativa;
    }
}
