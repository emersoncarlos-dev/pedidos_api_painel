package com.plataforma.pedidos_api;

import com.plataforma.pedidos_api.config.BancoDeDados;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PedidosApiApplication {

	public static void main(String[] args) {
		String url = System.getenv("DATABASE_URL");
		if (url != null && !url.isBlank()) {
			BancoDeDados.converter(url).forEach(System::setProperty);
		}
		SpringApplication.run(PedidosApiApplication.class, args);
	}

}
