package com.ifmg.model;

public class Endereco {
    private long id;
    private String logradouro, numero, complemento, bairro, cidade, estado, cep;

    public Endereco(String logradouro, String numero, String bairro, String cidade, String estado, String cep) {
        this.logradouro = logradouro;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getLogradouro() {
        return logradouro;
    }
    // Getters e Setters omitidos por brevidade
}
