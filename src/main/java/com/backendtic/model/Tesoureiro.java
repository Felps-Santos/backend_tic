package com.backendtic.model;

import com.backendtic.service.RelatorioGeravel;
import java.time.LocalDate;

public class Tesoureiro extends Usuario implements RelatorioGeravel {

    public Tesoureiro() {
    }

    public Tesoureiro(String nome, String cpf, LocalDate dataNascimento, String telefone, String email, String login, String senha) {
        super(nome, cpf, dataNascimento, telefone, email, login, senha);
    }

    public void registrarMovimentacao(MovimentacaoFinanceira movimentacao) {
        System.out.println("Movimentação registrada: " + movimentacao.getDescricao());
    }

    public Relatorio gerarRelatorioFinanceiro() {
        return new Relatorio();
    }

    @Override
    public Relatorio gerarRelatorio() {
        return gerarRelatorioFinanceiro();
    }

    @Override
    public void executarFuncaoPrincipal() {
        System.out.println("Tesoureiro gerencia entradas, saídas e relatórios financeiros.");
    }
}
