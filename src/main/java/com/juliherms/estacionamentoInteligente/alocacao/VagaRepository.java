package com.juliherms.estacionamentoInteligente.alocacao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VagaRepository extends JpaRepository<Vaga, Long> {
    Vaga findByCodigoVaga(String codigoVaga);

    Optional<Vaga> findFirstByDisponivelTrue();

    Optional<Vaga> findByPlacaVeiculo(String placaVeiculo);
}
