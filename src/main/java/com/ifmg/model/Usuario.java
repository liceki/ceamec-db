package com.ifmg.model;

public class Usuario {
    private long id;
    private String login, senha, email;

    public Usuario() {
    }

    public Usuario(String login, String senha, String email) {
        this.login = login;
        this.senha = senha;
        this.email = email;
    }

    public long getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setLogin(String l) {
        this.login = l;
    }

    public void setSenha(String s) {
        this.senha = s;
    }

    public void setEmail(String e) {
        this.email = e;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Usuario{" + "id=" + id + ", login='" + login + '\'' + ", email='" + email + '\'' + '}';
    }
}
