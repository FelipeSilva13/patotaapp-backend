package com.patotaapp.backend.service;

import com.patotaapp.backend.dto.DashboardDTO;
import com.patotaapp.backend.dto.JogoResponseDTO;
import com.patotaapp.backend.model.Jogo;
import com.patotaapp.backend.model.Usuario;
import com.patotaapp.backend.repository.JogoRepository;
import com.patotaapp.backend.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class JogoService {

    private final JogoRepository jogoRepository;
    private final UsuarioRepository usuarioRepository;

    public JogoService(JogoRepository jogoRepository, UsuarioRepository usuarioRepository) {
        this.jogoRepository = jogoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public DashboardDTO getDashboardData() {
        // 1. Next Game
        Optional<Jogo> proximoJogoOpt = jogoRepository.findFirstByDataGreaterThanEqualOrderByDataAscHorarioAsc(LocalDate.now());
        JogoResponseDTO proximoJogoDTO = null;
        if (proximoJogoOpt.isPresent()) {
            Jogo jogo = proximoJogoOpt.get();
            proximoJogoDTO = new JogoResponseDTO(
                    jogo.getId(),
                    jogo.getData(),
                    jogo.getHorario(),
                    jogo.getLocal(),
                    jogo.getConfirmados().size()
            );
        }

        // 2. Total Players
        Long totalJogadores = usuarioRepository.count();

        // 3. Stats
        Long jogosRealizados = jogoRepository.countByFinalizadoTrue();
        Long vitorias = jogoRepository.countByVitoriaPatotaTrueAndFinalizadoTrue();
        
        Double percentualVitorias = 0.0;
        if (jogosRealizados > 0) {
            percentualVitorias = (double) vitorias / jogosRealizados * 100;
        }

        // 4. Average Attendance
        // Sum of confirmed players in finalized games / (games count * total players at that time?)
        // Let's simplify: Sum of confirmed players / Total games. 
        // The screenshot shows 82%. This looks like (Average Attendance Count / Total Squad Size).
        // Let's do: (Sum of confirmed in finalized games) / (Finalized Games Count). This gives avg number of people.
        // Then divide by current totalJogadores to get %.
        
        Double presencaMedia = 0.0;
        List<Jogo> finalizedGames = jogoRepository.findByFinalizadoTrue();
        if (!finalizedGames.isEmpty() && totalJogadores > 0) {
            long totalPresencas = finalizedGames.stream()
                    .mapToLong(j -> j.getConfirmados().size())
                    .sum();
            double mediaPessoas = (double) totalPresencas / finalizedGames.size();
            presencaMedia = (mediaPessoas / totalJogadores) * 100;
        }

        return new DashboardDTO(
                proximoJogoDTO,
                totalJogadores,
                Math.round(presencaMedia * 10.0) / 10.0, // Round to 1 decimal
                jogosRealizados,
                Math.round(percentualVitorias * 10.0) / 10.0
        );
    }

    public void confirmarPresenca(Long jogoId, Long usuarioId) {
        Jogo jogo = jogoRepository.findById(jogoId)
                .orElseThrow(() -> new RuntimeException("Jogo não encontrado"));
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        jogo.getConfirmados().add(usuario);
        jogoRepository.save(jogo);
    }
    
    public void removerPresenca(Long jogoId, Long usuarioId) {
        Jogo jogo = jogoRepository.findById(jogoId)
                .orElseThrow(() -> new RuntimeException("Jogo não encontrado"));
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        jogo.getConfirmados().remove(usuario);
        jogoRepository.save(jogo);
    }
}
