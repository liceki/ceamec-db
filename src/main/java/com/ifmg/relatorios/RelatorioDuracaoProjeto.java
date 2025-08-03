package com.ifmg.relatorios;

public class RelatorioDuracaoProjeto {
    private String nomeProjeto;
    private int duracaoEmDias;
    private int mesesCompletos;

    public RelatorioDuracaoProjeto(String nome, int dias, int meses) {
        this.nomeProjeto = nome;
        this.duracaoEmDias = dias;
        this.mesesCompletos = meses;
    }

    @Override
    public String toString() {
        return String.format("Projeto: %-30s | Duração: %d dias (%d meses completos)", nomeProjeto, duracaoEmDias, mesesCompletos);
    }
}
