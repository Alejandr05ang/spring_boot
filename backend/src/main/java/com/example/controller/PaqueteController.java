package com.example.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.dto.PaqueteDTO;
import com.example.service.PaqueteService;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/paquetes")
public class PaqueteController {
    @Autowired
    private PaqueteService paqueteService;

    @PostMapping
    public PaqueteDTO registrarPaquete(@RequestBody PaqueteDTO paqueteDTO) {
        return paqueteService.registrarPaquete(paqueteDTO);
    }

    @GetMapping
    public List<PaqueteDTO> listarPaquetes() {
        return paqueteService.listarPaquetes();
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> handleBadRequest(ResponseStatusException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", ex.getStatusCode().value());
        body.put("error", ex.getReason() != null ? ex.getReason() : ex.getMessage());
        body.put("detail", ex.getReason());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
}
