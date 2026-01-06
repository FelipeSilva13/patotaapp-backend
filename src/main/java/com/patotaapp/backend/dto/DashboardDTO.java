package com.patotaapp.backend.dto;

public class DashboardDTO {
    private JogoResponseDTO proximoJogo;
    private Long totalJogadores;
    private Double presencaMedia;
    private Long jogosRealizados;
    private Double vitoriasPatota; // Percentage

    public DashboardDTO(JogoResponseDTO proximoJogo, Long totalJogadores, Double presencaMedia, Long jogosRealizados, Double vitoriasPatota) {
        this.proximoJogo = proximoJogo;
        this.totalJogadores = totalJogadores;
        this.presencaMedia = presencaMedia;
        this.jogosRealizados = jogosRealizados;
        this.vitoriasPatota = vitoriasPatota;
    }

    // Getters
    public JogoResponseDTO getProximoJogo() { return proximoJogo; }
    public Long getTotalJogadores() { return totalJogadores; }
    public Double getPresencaMedia() { return presencaMedia; }
    public Long getJogosRealizados() { return jogosRealizados; }
    public Double getVitoriasPatota() { return vitoriasPatota; }
}
