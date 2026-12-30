package com.plataforma.pedidos_api;

import com.plataforma.pedidos_api.config.BancoDeDados;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BancoDeDadosTest {

    @Test
    void converteDatabaseUrl() {
        // dados inventados para o teste
        String endereco = "app:s%40nha" + "@meu_banco:5432/pedidos";
        var props = BancoDeDados.converter("postgres://" + endereco);
        assertEquals("jdbc:postgresql://meu_banco:5432/pedidos", props.get("spring.datasource.url"));
        assertEquals("s@nha", props.get("spring.datasource.password"));
    }
}
