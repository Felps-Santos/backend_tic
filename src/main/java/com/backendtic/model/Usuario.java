package com.backendtic.model;

import com.backendtic.service.Autenticavel;
import java.time.LocalDate;

public abstract class Usuario extends Pessoa implements Autenticavel {

    private String login;
    private String senha;
    private boolean ativo = true;

    public Usuario() {
    }

    public Usuario(String nome, String cpf, LocalDate dataNascimento, String telefone, String email, String login, String senha) {
        super(nome, cpf, dataNascimento, telefone, email);
        this.login = login;
        this.senha = senha;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login != null && this.senha != null && this.login.equals(login) && this.senha.equals(senha) && ativo;
    }

    public void alterarSenha(String novaSenha) {
        this.senha = novaSenha;
    }

    public abstract void executarFuncaoPrincipal();

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
