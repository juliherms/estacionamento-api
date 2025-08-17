package com.juliherms.estacionamentoInteligente.faturamento;

import com.juliherms.estacionamentoInteligente.eventos.SaidaVeiculoEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Duration;

@Slf4j
@Service
public class FaturamentoService {

    private final FaturaRepository faturaRepository;

    public FaturamentoService(FaturaRepository faturaRepository) {
        this.faturaRepository = faturaRepository;
    }

    @EventListener
    public void handleSaidaVeiculo(SaidaVeiculoEvent event) {

        // obtem o tempo de permanência do veículo
        Duration duration = Duration.between(event.horaEntrada(), event.horaSaida());

        BigDecimal valor = BigDecimal.valueOf(Math.max(20, (duration.toMinutes() / 60) * 10));

        Fatura fatura = new Fatura(null, event.placa(), valor, event.horaSaida());

        faturaRepository.save(fatura);

        log.info("Fatura {} para o veículo {} que permaneceu de {} até {} em nosso estacionamento", fatura.getValor(),
                fatura.getPlaca(), event.horaEntrada(), event.horaSaida());
    }
}
