package com.fintech.controller;

import com.fintech.dto.TransaccionDTO;
import com.fintech.service.TransaccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/transacciones")
public class TransaccionController {
    @Autowired
    private TransaccionService transaccionService;

    @GetMapping
    public List<TransaccionDTO> getAllTransacciones() {
        return transaccionService.getAllTransacciones();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransaccionDTO> getTransaccionById(@PathVariable Long id) {
        return transaccionService.getTransaccionById(id);
    }

    @PostMapping
    public TransaccionDTO createTransaccion(@RequestBody TransaccionDTO transaccionDTO) {
        return transaccionService.createTransaccion(transaccionDTO);
    }

    @PutMapping("/{id}")
    public TransaccionDTO updateTransaccion(@PathVariable Long id, @RequestBody TransaccionDTO transaccionDTO) {
        return transaccionService.updateTransaccion(id, transaccionDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteTransaccion(@PathVariable Long id) {
        transaccionService.deleteTransaccion(id);
    }
}