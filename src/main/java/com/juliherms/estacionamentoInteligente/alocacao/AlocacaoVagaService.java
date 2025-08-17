package com.juliherms.estacionamentoInteligente.alocacao;

import com.juliherms.estacionamentoInteligente.eventos.EntradaVeiculoEvent;
import com.juliherms.estacionamentoInteligente.eventos.SaidaVeiculoEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AlocacaoVagaService {

    private final VagaRepository vagaRepository;

    public AlocacaoVagaService(VagaRepository vagaRepository) {
        this.vagaRepository = vagaRepository;
    }

    @EventListener
    public void handleEntradaVeiculo(EntradaVeiculoEvent event){
        Vaga vaga = vagaRepository.findFirstByDisponivelTrue()
                .orElseThrow(() -> new RuntimeException("Não há vagas disponíveis"));

        vaga.setDisponivel(false);
        vaga.setPlacaVeiculo(event.placa());
        vagaRepository.save(vaga);

        log.info("Vaga {} alocada com sucesso para o veículo {}", vaga.getId(), event.placa());
    }

    @EventListener
    public void handleSaidaVeiculo(SaidaVeiculoEvent event) {
        Vaga vaga = vagaRepository.findByPlacaVeiculo(event.placa())
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado ou já saiu"));

        vaga.setDisponivel(true);
        vaga.setPlacaVeiculo(null);

        vagaRepository.save(vaga);

        log.info("Vaga {} liberada com sucesso para o veículo {}", vaga.getId(), event.placa());
    }
}
