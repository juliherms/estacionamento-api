package com.juliherms.estacionamentoInteligente.entrada;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EntradaEstacionamentoRepository extends JpaRepository<EntradaEstacionamento, Long>  {

    EntradaEstacionamento findByPlaca(String placa);

    Optional<EntradaEstacionamento> findByPlacaAndAtivo(String placa, boolean ativo);
}
