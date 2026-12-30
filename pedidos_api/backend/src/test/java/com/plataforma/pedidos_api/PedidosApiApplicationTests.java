package com.plataforma.pedidos_api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable(named = "DB_URL", matches = ".+")
class PedidosApiApplicationTests {

	@Test
	void contextLoads() {
	}

}
