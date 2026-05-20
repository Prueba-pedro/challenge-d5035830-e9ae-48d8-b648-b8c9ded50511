package com.fintech.service;

import com.fintech.data.Cliente;
import com.fintech.dto.ClienteDTO;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {
    public List<Cliente> getAllClientes() {
        // Implementar
        return null;
    }

    public Optional<Cliente> getClienteById(Long id) {
        // Implementar
        return Optional.empty();
    }

    public Cliente createCliente(ClienteDTO clienteDTO) {
        // Implementar
        return null;
    }

    public Cliente updateCliente(Long id, ClienteDTO clienteDTO) {
        // Implementar
        return null;
    }

    public void deleteCliente(Long id) {
        // Implementar
    }
}