package com.example.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "paquete")
public class Paquete {
    @Id
    @JsonProperty("codigo_rastreo")
    private String codigoRastreo;
    @JsonProperty("destinatario")
    private String destinatario;
    @JsonProperty("peso_kg")
    private float pesoKg;
    @JsonProperty("tipo_envio")
    private String tipoEnvio;
    @JsonProperty("zona_destino")
    private String zonaDestino;

    // Calculated attributes
    @JsonProperty("costo_total")
    private float costoTotal;
    @JsonProperty("etiqueta_logistica")
    private String etiquetaLogistica;

    public Paquete() {}

    public Paquete(String codigoRastreo, String destinatario, float pesoKg, String tipoEnvio, String zonaDestino) {
        this.codigoRastreo = codigoRastreo;
        this.destinatario = destinatario;
        this.pesoKg = pesoKg;
        this.tipoEnvio = tipoEnvio;
        this.zonaDestino = zonaDestino;
    }

    // Getters and setters
    public String getCodigoRastreo() { return codigoRastreo; }
    public void setCodigoRastreo(String codigoRastreo) { this.codigoRastreo = codigoRastreo; }

    public String getDestinatario() { return destinatario; }
    public void setDestinatario(String destinatario) { this.destinatario = destinatario; }

    public float getPesoKg() { return pesoKg; }
    public void setPesoKg(float pesoKg) { this.pesoKg = pesoKg; }

    public String getTipoEnvio() { return tipoEnvio; }
    public void setTipoEnvio(String tipoEnvio) { this.tipoEnvio = tipoEnvio; }

    public String getZonaDestino() { return zonaDestino; }
    public void setZonaDestino(String zonaDestino) { this.zonaDestino = zonaDestino; }

    public float getCostoTotal() { return costoTotal; }
    public void setCostoTotal(float costoTotal) { this.costoTotal = costoTotal; }

    public String getEtiquetaLogistica() { return etiquetaLogistica; }
    public void setEtiquetaLogistica(String etiquetaLogistica) { this.etiquetaLogistica = etiquetaLogistica; }
}

/*
SQL TABLAS POSTGRESQL
CREATE TABLE paquete (
    codigo_rastreo VARCHAR(255) PRIMARY KEY,
    destinatario VARCHAR(255) NOT NULL,
    peso_kg REAL NOT NULL,
    tipo_envio VARCHAR(255) NOT NULL,
    zona_destino VARCHAR(255) NOT NULL,
    costo_total REAL,
    etiqueta_logistica VARCHAR(255)
);

INSERT INTO paquete (codigo_rastreo, destinatario, peso_kg, tipo_envio, zona_destino, costo_total, etiqueta _logisitica) VALUES
('PKG-001', 'Juan Perez', 1.5, 'Standard', 'Zona A', 5.0, '001JU6'),
('PKG-002', 'Maria Gomez', 3.0, 'Express', 'Zona B', 10.75, '002MA6'),
('PKG-003', 'Carlos Ruiz', 0.5, 'Standard', 'Zona C', 5.0, '003CA6');
*/