package com.juliherms.estacionamentoInteligente.eventos;

import java.time.LocalDateTime;

public record SaidaVeiculoEvent(String placa, LocalDateTime horaEntrada, LocalDateTime horaSaida) {
}
