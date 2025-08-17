package com.juliherms.estacionamentoInteligente.entrada;

import com.juliherms.estacionamentoInteligente.eventos.EntradaVeiculoEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EntradaService {

    private final EntradaEstacionamentoRepository repository;
    private final ApplicationEventPublisher publisher;

    public EntradaService(EntradaEstacionamentoRepository repository, ApplicationEventPublisher publisher) {
        this.repository = repository;
        this.publisher = publisher;
    }

    public void entradaVeiculo(String placa) {
        EntradaEstacionamento entrada =
                new EntradaEstacionamento(null, placa, LocalDateTime.now(),null,true);
        repository.save(entrada);

        publisher.publishEvent(new EntradaVeiculoEvent(placa, entrada.getHoraEntrada()));
    }
}
