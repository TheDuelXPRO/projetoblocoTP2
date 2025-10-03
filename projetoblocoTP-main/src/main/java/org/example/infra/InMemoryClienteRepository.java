package org.example.infra;

import org.example.domain.Cliente;
import org.example.domain.Email;
import org.example.ports.ClienteRepository;

import java.util.*;

public class InMemoryClienteRepository implements ClienteRepository {

    private final Map<UUID, Cliente> storage = new HashMap<>();

    @Override
    public Optional<Cliente> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Cliente> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public UUID create(String nome, String email) {
        UUID id = UUID.randomUUID();
        Cliente cliente = new Cliente(id, nome, new Email(email));
        storage.put(id, cliente);
        return id;
    }

    @Override
    public void update(UUID id, String nome, String email) {
        Cliente cliente = storage.get(id);
        if (cliente != null) {
            cliente.setNome(nome);
            cliente.setEmail(new Email(email));
            storage.put(id, cliente);
        }
    }

    @Override
    public void delete(UUID id) {
        storage.remove(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return storage.values().stream()
                .anyMatch(c -> c.getEmail().toString().equalsIgnoreCase(email));
    }
}
