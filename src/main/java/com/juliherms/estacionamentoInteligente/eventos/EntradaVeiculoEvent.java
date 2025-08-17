package com.juliherms.estacionamentoInteligente.eventos;

import java.time.LocalDateTime;

public record EntradaVeiculoEvent(String placa, LocalDateTime HoraEntrada) {
}
