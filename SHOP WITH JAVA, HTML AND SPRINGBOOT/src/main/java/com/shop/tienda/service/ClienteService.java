package com.shop.tienda.service;

import com.shop.tienda.model.Cliente;
import com.shop.tienda.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo) {
        this.repo = repo;
    }

    public List<Cliente> listarClientes() {
        return repo.findAll();
    }

    public void guardarCliente(Cliente cliente) {
        repo.save(cliente);
    }

    public Cliente obtenerClientePorId(Long id) {  // <-- CAMBIADO A Long
        return repo.findById(id).orElse(null);
    }

    public void eliminarCliente(Long id) {  // <-- CAMBIADO A Long
        repo.deleteById(id);
    }
}
