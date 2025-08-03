package com.ifmg.relatorios;

// --- DTOs para Relatórios ---
public class RelatorioArrecadacaoDoador {
    private String nomeDoador;
    private double totalDoado;

    public RelatorioArrecadacaoDoador(String nome, double total) {
        this.nomeDoador = nome;
        this.totalDoado = total;
    }

    @Override
    public String toString() {
        return String.format("Doador: %-30s | Total Arrecadado: R$ %.2f", nomeDoador, totalDoado);
    }
}
