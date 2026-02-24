package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.dto.PaqueteDTO;
import com.example.entity.Paquete;
import com.example.repository.PaqueteRepository;

@Service
public class PaqueteService {
    @Autowired
    private PaqueteRepository paqueteRepository;

    public PaqueteDTO registrarPaquete(PaqueteDTO dto) {
        Paquete paquete = dtoToEntity(dto);
        // Validación de prefijo
        if (!paquete.getCodigoRastreo().startsWith("PKG-")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El código de rastreo debe empezar con 'PKG-'");
        }

        // Validación de duplicado
        if (paqueteRepository.existsById(paquete.getCodigoRastreo())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El código de rastreo ya existe. No se puede registrar un duplicado.");
        }
        

        // Cálculo del costo total
        float costo = 5.0f;
        if (paquete.getPesoKg() > 2.0f) {
            costo += 2.5f * (paquete.getPesoKg() - 2.0f);
        }
        if (paquete.getTipoEnvio().equalsIgnoreCase("Express")) {
            costo *= 1.3f;
        }
        if (paquete.getZonaDestino().toLowerCase().endsWith("a")) {
            costo -= 1.5f;
        }
        if (costo < 0) costo = 0;
        paquete.setCostoTotal(costo);

        // Generación de etiqueta logística
        String rastreo = paquete.getCodigoRastreo();
        String ultimos3 = rastreo.substring(rastreo.length() - 3);
        String primeras2 = paquete.getDestinatario().substring(0, 2).toUpperCase();
        int zonaLen = paquete.getZonaDestino().length();
        String etiqueta = ultimos3 + primeras2 + zonaLen;
        paquete.setEtiquetaLogistica(etiqueta);

        Paquete saved = paqueteRepository.save(paquete);
        return entityToDto(saved);
    }

    public java.util.List<PaqueteDTO> listarPaquetes() {
        return paqueteRepository.findAll().stream()
            .map(this::entityToDto)
            .toList();
    }

    private Paquete dtoToEntity(PaqueteDTO dto) {
        Paquete p = new Paquete();
        p.setCodigoRastreo(dto.getCodigoRastreo());
        p.setDestinatario(dto.getDestinatario());
        p.setPesoKg(dto.getPesoKg());
        p.setTipoEnvio(dto.getTipoEnvio());
        p.setZonaDestino(dto.getZonaDestino());
        // Los campos calculados se asignan en la lógica
        return p;
    }

    private PaqueteDTO entityToDto(Paquete p) {
        PaqueteDTO dto = new PaqueteDTO();
        dto.setCodigoRastreo(p.getCodigoRastreo());
        dto.setDestinatario(p.getDestinatario());
        dto.setPesoKg(p.getPesoKg());
        dto.setTipoEnvio(p.getTipoEnvio());
        dto.setZonaDestino(p.getZonaDestino());
        dto.setCostoTotal(p.getCostoTotal());
        dto.setEtiquetaLogistica(p.getEtiquetaLogistica());
        return dto;
    }
}
