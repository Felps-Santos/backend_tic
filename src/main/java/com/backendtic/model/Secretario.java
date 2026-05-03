package com.backendtic.model;

import com.backendtic.service.RelatorioGeravel;
import java.time.LocalDate;

public class Secretario extends Usuario implements RelatorioGeravel {

    public Secretario() {
    }

    public Secretario(String nome, String cpf, LocalDate dataNascimento, String telefone, String email, String login, String senha) {
        super(nome, cpf, dataNascimento, telefone, email, login, senha);
    }

    public void cadastrarMembro(Membro membro) {
        System.out.println("Secretário cadastrando membro: " + membro.getNome());
    }

    public void gerarDocumento(Documento documento) {
        documento.gerarDocumento();
    }

    @Override
    public Relatorio gerarRelatorio() {
        return new Relatorio();
    }

    @Override
    public void executarFuncaoPrincipal() {
        System.out.println("Secretário gerencia cadastros, documentos e relatórios.");
    }
}
