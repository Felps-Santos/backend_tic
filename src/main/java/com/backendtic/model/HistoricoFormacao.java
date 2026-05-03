package com.backendtic.model;

import com.backendtic.enums.StatusFormacao;
import java.time.LocalDate;

public class HistoricoFormacao {

    private Long id;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private StatusFormacao status;
    private Membro membro;
    private EtapaFormacao etapa;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public StatusFormacao getStatus() {
        return status;
    }

    public void setStatus(StatusFormacao status) {
        this.status = status;
    }

    public Membro getMembro() {
        return membro;
    }

    public void setMembro(Membro membro) {
        this.membro = membro;
    }

    public EtapaFormacao getEtapa() {
        return etapa;
    }

    public void setEtapa(EtapaFormacao etapa) {
        this.etapa = etapa;
    }
}
