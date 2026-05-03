package com.backendtic.model;

import com.backendtic.enums.TipoReuniao;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Reuniao {

    private Long id;
    private LocalDateTime dataHora;
    private TipoReuniao tipo;
    private String descricao;
    private Grupo grupo;
    private List<Presenca> presencas = new ArrayList<>();

    public void adicionarPresenca(Presenca presenca) {
        presencas.add(presenca);
        presenca.setReuniao(this);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public TipoReuniao getTipo() {
        return tipo;
    }

    public void setTipo(TipoReuniao tipo) {
        this.tipo = tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Grupo getGrupo() {
        return grupo;
    }

    public void setGrupo(Grupo grupo) {
        this.grupo = grupo;
    }

    public List<Presenca> getPresencas() {
        return presencas;
    }

    public void setPresencas(List<Presenca> presencas) {
        this.presencas = presencas;
    }
}
