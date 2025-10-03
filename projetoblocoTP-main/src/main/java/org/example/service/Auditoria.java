package org.example.service;

import org.example.domain.Cliente;

public interface Auditoria {
    void registrarCriacao(Cliente c);
    void registrarAtualizacao(Cliente c);
    void registrarExclusao(Cliente c);
}
