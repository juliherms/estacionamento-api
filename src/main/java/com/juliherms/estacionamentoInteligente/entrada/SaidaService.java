package com.juliherms.estacionamentoInteligente.entrada;

import com.juliherms.estacionamentoInteligente.eventos.SaidaVeiculoEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SaidaService {

    private final EntradaEstacionamentoRepository entradaRepository;
    private final ApplicationEventPublisher publisher;

    public SaidaService(EntradaEstacionamentoRepository entradaRepository,
                        ApplicationEventPublisher publisher) {
        this.entradaRepository = entradaRepository;
        this.publisher = publisher;
    }

    public void saidaVeiculo(String placa) {
       EntradaEstacionamento entrada = entradaRepository.findByPlacaAndAtivo(placa,true)
               .orElseThrow(() -> new RuntimeException("Veículo não encontrado ou já saiu"));

       entrada.setHoraSaida(LocalDateTime.now());
       entrada.setAtivo(false);

       entradaRepository.save(entrada);

       publisher.publishEvent(new SaidaVeiculoEvent(
               placa, entrada.getHoraSaida(), entrada.getHoraEntrada()
       ));
    }
}
