package com.backendtic.model;

import com.backendtic.enums.StatusSolicitacao;
import com.backendtic.enums.TipoSolicitacao;
import com.backendtic.service.Aprovavel;
import java.time.LocalDate;

public class Solicitacao implements Aprovavel {

    private Long id;
    private TipoSolicitacao tipo;
    private LocalDate dataSolicitacao;
    private StatusSolicitacao status;
    private String motivo;
    private Membro membro;

    @Override
    public void aprovar() {
        this.status = StatusSolicitacao.APROVADA;
    }

    @Override
    public void reprovar() {
        this.status = StatusSolicitacao.REPROVADA;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoSolicitacao getTipo() {
        return tipo;
    }

    public void setTipo(TipoSolicitacao tipo) {
        this.tipo = tipo;
    }

    public LocalDate getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(LocalDate dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }

    public StatusSolicitacao getStatus() {
        return status;
    }

    public void setStatus(StatusSolicitacao status) {
        this.status = status;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Membro getMembro() {
        return membro;
    }

    public void setMembro(Membro membro) {
        this.membro = membro;
    }
}
