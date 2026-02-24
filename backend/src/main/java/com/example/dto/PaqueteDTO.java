package com.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaqueteDTO {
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
    @JsonProperty("costo_total")
    private float costoTotal;
    @JsonProperty("etiqueta_logistica")
    private String etiquetaLogistica;

    public PaqueteDTO() {}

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
