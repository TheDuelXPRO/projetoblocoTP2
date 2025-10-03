package org.example.service;

import org.example.domain.Cliente;
import org.example.exceptions.NotFoundException;
import org.example.exceptions.ValidationException;
import org.example.ports.ClienteRepository;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class ClienteService {
    public static final String ERR_EMAIL_DUPLICADO = "E-mail já cadastrado";
    public static final String ERR_ID_INEXISTENTE = "Cliente não encontrado";

    private final ClienteRepository repo;
    private final Auditoria auditoria;

    public ClienteService(ClienteRepository repo, Auditoria auditoria) {
        this.repo = Objects.requireNonNull(repo);
        this.auditoria = Objects.requireNonNull(auditoria);
    }

    public Cliente findById(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException(ERR_ID_INEXISTENTE));
    }

    public List<Cliente> findAll() {
        return repo.findAll();
    }

    public UUID create(String nome, String email) {
        validarEmailDuplicado(email);
        UUID id = repo.create(nome, email);
        Cliente c = repo.findById(id).orElseThrow(() -> new NotFoundException(ERR_ID_INEXISTENTE));
        auditoria.registrarCriacao(c);
        return id;
    }

    public void update(UUID id, String nome, String email) {
        if (!repo.findById(id).isPresent()) {
            throw new NotFoundException(ERR_ID_INEXISTENTE);
        }
        validarEmailDuplicado(email, id);
        repo.update(id, nome, email);
        Cliente c = repo.findById(id).orElseThrow(() -> new NotFoundException(ERR_ID_INEXISTENTE));
        auditoria.registrarAtualizacao(c);
    }

    public void delete(UUID id) {
        Cliente c = repo.findById(id).orElseThrow(() -> new NotFoundException(ERR_ID_INEXISTENTE));
        repo.delete(id);
        auditoria.registrarExclusao(c);
    }

    private void validarEmailDuplicado(String email) {
        if (repo.existsByEmail(email)) {
            throw new ValidationException(ERR_EMAIL_DUPLICADO);
        }
    }

    private void validarEmailDuplicado(String email, UUID idAtual) {
        Cliente existente = repo.findAll().stream()
                .filter(c -> c.getEmail().toString().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);

        if (existente != null && !existente.getId().equals(idAtual)) {
            throw new ValidationException(ERR_EMAIL_DUPLICADO);
        }
    }
}
