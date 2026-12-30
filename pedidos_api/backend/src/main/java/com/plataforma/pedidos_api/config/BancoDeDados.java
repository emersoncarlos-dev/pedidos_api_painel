package com.plataforma.pedidos_api.config;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Converte a DATABASE_URL (postgres://usuario:senha@host:porta/banco) para o formato do Java. */
public final class BancoDeDados {

    private static final Pattern URL = Pattern.compile("^postgres(?:ql)?://([^:]+):(.*)@([^@/]+)/(.+)$");

    private BancoDeDados() {}

    public static Map<String, String> converter(String databaseUrl) {
        Matcher m = URL.matcher(databaseUrl);
        if (!m.matches()) {
            throw new IllegalStateException("DATABASE_URL em formato inesperado");
        }
        return Map.of(
                "spring.datasource.url", "jdbc:postgresql://" + m.group(3) + "/" + m.group(4),
                "spring.datasource.username", decodificar(m.group(1)),
                "spring.datasource.password", decodificar(m.group(2)));
    }

    private static String decodificar(String valor) {
        return URLDecoder.decode(valor.replace("+", "%2B"), StandardCharsets.UTF_8);
    }
}
