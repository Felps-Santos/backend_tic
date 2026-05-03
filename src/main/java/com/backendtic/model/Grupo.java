package com.backendtic.model;

import com.backendtic.enums.StatusGrupo;
import java.util.ArrayList;
import java.util.List;

public class Grupo {

    private Long id;
    private String nome;
    private StatusGrupo status;
    private List<Membro> membros = new ArrayList<>();
    private List<Formador> formadores = new ArrayList<>();
    private List<Reuniao> reunioes = new ArrayList<>();

    public void adicionarMembro(Membro membro) {
        membros.add(membro);
    }

    public void removerMembro(Membro membro) {
        membros.remove(membro);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public StatusGrupo getStatus() {
        return status;
    }

    public void setStatus(StatusGrupo status) {
        this.status = status;
    }

    public List<Membro> getMembros() {
        return membros;
    }

    public void setMembros(List<Membro> membros) {
        this.membros = membros;
    }

    public List<Formador> getFormadores() {
        return formadores;
    }

    public void setFormadores(List<Formador> formadores) {
        this.formadores = formadores;
    }

    public List<Reuniao> getReunioes() {
        return reunioes;
    }

    public void setReunioes(List<Reuniao> reunioes) {
        this.reunioes = reunioes;
    }
}
