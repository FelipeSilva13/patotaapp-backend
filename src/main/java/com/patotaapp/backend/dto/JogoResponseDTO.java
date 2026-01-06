package com.patotaapp.backend.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class JogoResponseDTO {
    private Long id;
    private LocalDate data;
    private LocalTime horario;
    private String local;
    private Integer confirmados;

    public JogoResponseDTO(Long id, LocalDate data, LocalTime horario, String local, Integer confirmados) {
        this.id = id;
        this.data = data;
        this.horario = horario;
        this.local = local;
        this.confirmados = confirmados;
    }

    // Getters
    public Long getId() { return id; }
    public LocalDate getData() { return data; }
    public LocalTime getHorario() { return horario; }
    public String getLocal() { return local; }
    public Integer getConfirmados() { return confirmados; }
}
