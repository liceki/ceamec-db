package com.ifmg.model;

public class Contribuinte {
    private long id;
    private String nome, telefone, email;
    private Endereco endereco;

    public Contribuinte(String nome, String telefone, String email, Endereco endereco) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }
    // Getters e Setters omitidos por brevidade
}
