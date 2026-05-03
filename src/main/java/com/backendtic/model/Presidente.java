package com.backendtic.model;

import java.time.LocalDate;

public class Presidente extends Usuario {

    public Presidente() {
    }

    public Presidente(String nome, String cpf, LocalDate dataNascimento, String telefone, String email, String login, String senha) {
        super(nome, cpf, dataNascimento, telefone, email, login, senha);
    }

    public void consultarRelatorios() {
        System.out.println("Consultando relatórios.");
    }

    public void autorizarSolicitacao(Solicitacao solicitacao) {
        solicitacao.aprovar();
    }

    @Override
    public void executarFuncaoPrincipal() {
        System.out.println("Presidente acompanha relatórios e autoriza processos.");
    }
}
