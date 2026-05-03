package com.backendtic.model;

import java.time.LocalDate;

public class Conselheiro extends Usuario {

    public Conselheiro() {
    }

    public Conselheiro(String nome, String cpf, LocalDate dataNascimento, String telefone, String email, String login, String senha) {
        super(nome, cpf, dataNascimento, telefone, email, login, senha);
    }

    public Aprovacao avaliarSolicitacao(Solicitacao solicitacao) {
        Aprovacao aprovacao = new Aprovacao();
        aprovacao.setSolicitacao(solicitacao);
        return aprovacao;
    }

    public void registrarParecer(String parecer) {
        System.out.println("Parecer registrado: " + parecer);
    }

    @Override
    public void executarFuncaoPrincipal() {
        System.out.println("Conselheiro avalia solicitações e registra pareceres.");
    }
}
