package com.juliherms.estacionamentoInteligente.entrada;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/estacionamento")
public class EntradaController {

    @Autowired
    private EntradaService entradaService;

    @Autowired
    private SaidaService saidaService;

    @PostMapping("/entrada")
    public ResponseEntity<String > entrada(@RequestParam String placa) {
        entradaService.entradaVeiculo(placa);
        return ResponseEntity.ok("Entrada do veiculo " + placa + " realizada com sucesso!");
    }

    @PostMapping("/saida")
    public ResponseEntity<String> exit(@RequestParam String placa) {
        saidaService.saidaVeiculo(placa);
        return ResponseEntity.ok("Saída do veiculo " + placa + " realizada com sucesso!");
    }

}
