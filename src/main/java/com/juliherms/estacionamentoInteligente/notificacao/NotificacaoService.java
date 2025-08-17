package com.juliherms.estacionamentoInteligente.notificacao;

import com.juliherms.estacionamentoInteligente.eventos.EntradaVeiculoEvent;
import com.juliherms.estacionamentoInteligente.eventos.SaidaVeiculoEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotificacaoService {

    @EventListener
    public void notificarEntradaVeiculo(EntradaVeiculoEvent event) {
        log.info("Notificacao: Entrada do veiculo {} realizada! {}", event.placa(), event.HoraEntrada());
        //Integrar por e-mail ou twilio no futuro
    }

    @EventListener
    public void notificarSaidaVeiculo(SaidaVeiculoEvent event) {
        log.info("Notificacao: Saída do veiculo {} realizada! {}", event.placa(), event.horaSaida());
    }
}
