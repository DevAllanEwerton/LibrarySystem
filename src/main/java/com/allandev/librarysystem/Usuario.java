package com.allandev.librarysystem;

import java.util.UUID;

public class Usuario {
    private final UUID id;
    private String nome;
    private String email;
    private String telefone;

    public Usuario(String nome, String email, String telefone) {
        Validador.texto("Nome", nome);
        Validador.email("Email", email);
        Validador.texto("Telefone", telefone);

        this.id = UUID.randomUUID();
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setNome(String nome) {
        Validador.texto("Nome", nome);
        this.nome = nome;
    }

    public void setEmail(String email) {
        Validador.email("Email", email);
        this.email = email;
    }

    public void setTelefone(String telefone) {
        Validador.texto("Telefone", telefone);
        this.telefone = telefone;
    }
}
