package com.backendtic.model;

import java.math.BigDecimal;

public class SaidaFinanceira extends MovimentacaoFinanceira {

    private String destino;

    @Override
    public BigDecimal calcularImpactoSaldo() {
        return getValor().negate();
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }
}
