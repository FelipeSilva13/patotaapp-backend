package com.patotaapp.backend.repository;

import com.patotaapp.backend.model.Jogo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface JogoRepository extends JpaRepository<Jogo, Long> {

    Optional<Jogo> findFirstByDataGreaterThanEqualOrderByDataAscHorarioAsc(LocalDate data);

    Long countByFinalizadoTrue();

    Long countByVitoriaPatotaTrueAndFinalizadoTrue();

    List<Jogo> findByFinalizadoTrue();
}
