package com.ifmg.model;



import java.time.LocalDateTime;

public class Doacao {
    private long id;
    private LocalDateTime data;
    private double quantidade;
    private String tipo;
    private Contribuinte contribuinte;
    private Usuario usuario;

    public Doacao(LocalDateTime data, double quantidade, String tipo, Contribuinte contribuinte, Usuario usuario) {
        this.data = data;
        this.quantidade = quantidade;
        this.tipo = tipo;
        this.contribuinte = contribuinte;
        this.usuario = usuario;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Contribuinte getContribuinte() {
        return contribuinte;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDateTime getData() {
        return data;
    }

    @Override
    public String toString() {
        return "Doacao{" + "id=" + id + ", data=" + data + ", quantidade=" + quantidade + ", tipo='" + tipo + '\'' +
                ", contribuinte=" + (contribuinte != null ? contribuinte.getNome() : "N/A") +
                ", usuario=" + (usuario != null ? usuario.getLogin() : "N/A") + '}';
    }
}
