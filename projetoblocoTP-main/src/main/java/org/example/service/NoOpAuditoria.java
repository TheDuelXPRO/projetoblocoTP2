package org.example.service;

import org.example.domain.Cliente;

public class NoOpAuditoria implements Auditoria {
    @Override public void registrarCriacao(Cliente c) {}
    @Override public void registrarAtualizacao(Cliente c) {}
    @Override public void registrarExclusao(Cliente c) {}
}
