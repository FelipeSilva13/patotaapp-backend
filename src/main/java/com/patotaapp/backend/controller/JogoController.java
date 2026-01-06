package com.patotaapp.backend.controller;

import com.patotaapp.backend.model.Jogo;
import com.patotaapp.backend.repository.JogoRepository;
import com.patotaapp.backend.service.JogoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jogadores")
@CrossOrigin(origins = "http://localhost:5173")
public class JogoController {

    private final JogoRepository jogoRepository;
    private final JogoService jogoService;

    public JogoController(JogoRepository jogoRepository, JogoService jogoService) {
        this.jogoRepository = jogoRepository;
        this.jogoService = jogoService;
    }

    // GET /jogos
    @GetMapping
    public List<Jogo> listarJogos() {
        return jogoRepository.findAll();
    }

    // POST /jogos
    @PostMapping
    public Jogo criarJogo(@RequestBody Jogo jogo) {
        return jogoRepository.save(jogo);
    }

    @PostMapping("/{id}/confirmar")
    public void confirmarPresenca(@PathVariable Long id, @RequestBody Long usuarioId) {
        jogoService.confirmarPresenca(id, usuarioId);
    }

    @PostMapping("/{id}/remover-presenca")
    public void removerPresenca(@PathVariable Long id, @RequestBody Long usuarioId) {
        jogoService.removerPresenca(id, usuarioId);
    }

}
