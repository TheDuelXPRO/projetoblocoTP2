package org.example.ports;

import org.example.domain.Cliente;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClienteRepository {

    Optional<Cliente> findById(UUID id);

    List<Cliente> findAll();

    UUID create(String nome, String email);

    void update(UUID id, String nome, String email);

    void delete(UUID id);

    boolean existsByEmail(String email);
}
