package com.patotaapp.backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "jogos")
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate data;

    private LocalTime horario;

    private String local;

    private Integer vagas;

    private Boolean finalizado = false;

    private Boolean vitoriaPatota = false;

    @ManyToMany
    @JoinTable(
            name = "jogo_confirmacoes",
            joinColumns = @JoinColumn(name = "jogo_id"),
            inverseJoinColumns = @JoinColumn(name = "usuario_id")
    )
    private Set<Usuario> confirmados = new HashSet<>();

    // Construtor
    public Jogo() {
    }

    public Jogo(LocalDate data, LocalTime horario, String local, Integer vagas) {
        this.data = data;
        this.horario = horario;
        this.local = local;
        this.vagas = vagas;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public Integer getVagas() {
        return vagas;
    }

    public void setVagas(Integer vagas) {
        this.vagas = vagas;
    }

    public Boolean getFinalizado() {
        return finalizado;
    }

    public void setFinalizado(Boolean finalizado) {
        this.finalizado = finalizado;
    }

    public Boolean getVitoriaPatota() {
        return vitoriaPatota;
    }

    public void setVitoriaPatota(Boolean vitoriaPatota) {
        this.vitoriaPatota = vitoriaPatota;
    }

    public Set<Usuario> getConfirmados() {
        return confirmados;
    }

    public void setConfirmados(Set<Usuario> confirmados) {
        this.confirmados = confirmados;
    }
}
