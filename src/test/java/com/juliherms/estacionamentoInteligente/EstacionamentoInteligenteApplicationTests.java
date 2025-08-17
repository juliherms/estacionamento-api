package com.juliherms.estacionamentoInteligente;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

@SpringBootTest
class EstacionamentoInteligenteApplicationTests {

	@Test
	void contextLoads() {
		ApplicationModules modules = ApplicationModules.of(EstacionamentoInteligenteApplication.class).verify();

		new Documenter(modules).writeDocumentation();
	}

}
