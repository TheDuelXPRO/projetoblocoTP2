package org.example.domain;

import java.util.UUID;

public class Cliente {
    private UUID id;
    private String nome;
    private Email email;

    public Cliente(UUID id, String nome, Email email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Email getEmail() {
        return email;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(Email email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return nome + " <" + email + ">";
    }
}
