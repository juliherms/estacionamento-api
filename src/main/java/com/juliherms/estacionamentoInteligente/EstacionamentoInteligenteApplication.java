package com.juliherms.estacionamentoInteligente;

import com.juliherms.estacionamentoInteligente.alocacao.Vaga;
import com.juliherms.estacionamentoInteligente.alocacao.VagaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EstacionamentoInteligenteApplication {

	public static void main(String[] args) {
		SpringApplication.run(EstacionamentoInteligenteApplication.class, args);
	}

	/**
	 * Método para inicializar as vagas no banco de dados.
	 * @param vagaRepository
	 * @return
	 */
	@Bean
	CommandLineRunner initSlots(VagaRepository vagaRepository) {
		return args -> {
			if (vagaRepository.count() == 0) {
				vagaRepository.save(new Vaga(null,"A1",true,null));
				vagaRepository.save(new Vaga(null,"A1",true,null));
				vagaRepository.save(new Vaga(null,"A1",true,null));
			}
		};
	}
}
