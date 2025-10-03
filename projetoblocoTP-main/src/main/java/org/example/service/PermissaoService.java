package org.example.service;

import org.example.domain.Status;

import java.util.Set;

public class PermissaoService {

    public Set<String> permissoesPara(Status status) {
        return switch (status) {
            case ATIVO -> Set.of("LER", "CRIAR", "ATUALIZAR", "DELETAR");
            case INATIVO -> Set.of("LER");
            case BLOQUEADO -> Set.of();
        };
    }
}
