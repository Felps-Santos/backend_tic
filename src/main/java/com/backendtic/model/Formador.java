package com.backendtic.model;

import java.time.LocalDate;

public class Formador extends Usuario {

    public Formador() {
    }

    public Formador(String nome, String cpf, LocalDate dataNascimento, String telefone, String email, String login, String senha) {
        super(nome, cpf, dataNascimento, telefone, email, login, senha);
    }

    public void registrarPresenca(Presenca presenca) {
        System.out.println("Presença registrada.");
    }

    public void acompanharFormacao(Membro membro) {
        System.out.println("Acompanhando formação de: " + membro.getNome());
    }

    @Override
    public void executarFuncaoPrincipal() {
        System.out.println("Formador acompanha formação e presença dos membros.");
    }
}
