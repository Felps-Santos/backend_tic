package com.backendtic.model;

import com.backendtic.enums.StatusMembro;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Membro extends Pessoa {

    private LocalDate dataIngresso;
    private StatusMembro status;
    private Double frequencia;
    private List<HistoricoFormacao> historicos = new ArrayList<>();

    public Solicitacao solicitarMudancaEtapa() {
        Solicitacao solicitacao = new Solicitacao();
        solicitacao.setMembro(this);
        return solicitacao;
    }

    public List<HistoricoFormacao> consultarHistorico() {
        return historicos;
    }

    public LocalDate getDataIngresso() {
        return dataIngresso;
    }

    public void setDataIngresso(LocalDate dataIngresso) {
        this.dataIngresso = dataIngresso;
    }

    public StatusMembro getStatus() {
        return status;
    }

    public void setStatus(StatusMembro status) {
        this.status = status;
    }

    public Double getFrequencia() {
        return frequencia;
    }

    public void setFrequencia(Double frequencia) {
        this.frequencia = frequencia;
    }

    public List<HistoricoFormacao> getHistoricos() {
        return historicos;
    }

    public void setHistoricos(List<HistoricoFormacao> historicos) {
        this.historicos = historicos;
    }
}
