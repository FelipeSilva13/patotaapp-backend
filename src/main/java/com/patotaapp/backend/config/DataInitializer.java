package com.patotaapp.backend.config;

import com.patotaapp.backend.model.Jogo;
import com.patotaapp.backend.model.Usuario;
import com.patotaapp.backend.repository.JogoRepository;
import com.patotaapp.backend.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final JogoRepository jogoRepository;

    public DataInitializer(UsuarioRepository usuarioRepository, JogoRepository jogoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.jogoRepository = jogoRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (usuarioRepository.count() == 0) {
            System.out.println("Inicializando dados de teste...");
            
            // 1. Create Users
            List<Usuario> usuarios = new ArrayList<>();
            for (int i = 1; i <= 28; i++) {
                usuarios.add(new Usuario("Jogador " + i, "jogador" + i + "@email.com"));
            }
            usuarioRepository.saveAll(usuarios);

            // 2. Create Past Games
            Random random = new Random();
            for (int i = 1; i <= 10; i++) {
                Jogo jogo = new Jogo();
                jogo.setData(LocalDate.now().minusWeeks(i));
                jogo.setHorario(LocalTime.of(16, 0));
                jogo.setLocal("Campo Centro Esportivo");
                jogo.setVagas(30);
                jogo.setFinalizado(true);
                // Random win (approx 58%)
                jogo.setVitoriaPatota(random.nextDouble() < 0.58);
                
                // Add random attendance (avg 82% of 28 ~= 23 players)
                int attendanceCount = 20 + random.nextInt(6); // 20 to 25
                for (int j = 0; j < attendanceCount; j++) {
                    jogo.getConfirmados().add(usuarios.get(j));
                }
                
                jogoRepository.save(jogo);
            }

            // 3. Create Next Game
            Jogo proximoJogo = new Jogo();
            proximoJogo.setData(LocalDate.now().plusDays(3)); // Saturday?
            proximoJogo.setHorario(LocalTime.of(16, 0));
            proximoJogo.setLocal("Campo Centro Esportivo");
            proximoJogo.setVagas(30);
            proximoJogo.setFinalizado(false);
            
            // Add some confirmations (12 as per screenshot)
            for (int i = 0; i < 12; i++) {
                proximoJogo.getConfirmados().add(usuarios.get(i));
            }
            jogoRepository.save(proximoJogo);

            System.out.println("Dados de teste inicializados!");
        }
    }
}
