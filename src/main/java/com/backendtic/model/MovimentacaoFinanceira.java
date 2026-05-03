package com.backendtic.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class MovimentacaoFinanceira {

    private Long id;
    private BigDecimal valor;
    private LocalDate data;
    private String descricao;
    private String categoria;

    public abstract BigDecimal calcularImpactoSaldo();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
