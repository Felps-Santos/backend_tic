package com.backendtic.model;

import java.math.BigDecimal;

public class EntradaFinanceira extends MovimentacaoFinanceira {

    private String origem;

    @Override
    public BigDecimal calcularImpactoSaldo() {
        return getValor();
    }

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }
}
