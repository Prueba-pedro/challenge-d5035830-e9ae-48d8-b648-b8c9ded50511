package com.fintech.service;

import com.fintech.data.Transaccion;
import com.fintech.dto.TransaccionDTO;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TransaccionService {
    public List<Transaccion> getAllTransacciones() {
        // Implementar
        return null;
    }

    public Optional<Transaccion> getTransaccionById(Long id) {
        // Implementar
        return Optional.empty();
    }

    public Transaccion createTransaccion(TransaccionDTO transaccionDTO) {
        // Implementar
        return null;
    }

    public Transaccion updateTransaccion(Long id, TransaccionDTO transaccionDTO) {
        // Implementar
        return null;
    }

    public void deleteTransaccion(Long id) {
        // Implementar
    }
}