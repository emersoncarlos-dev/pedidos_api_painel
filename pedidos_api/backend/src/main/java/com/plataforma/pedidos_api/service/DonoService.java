package com.plataforma.pedidos_api.service;

import com.plataforma.pedidos_api.dto.CadastroRequest;
import com.plataforma.pedidos_api.dto.ComercioRequest;
import com.plataforma.pedidos_api.exception.ConflitoException;
import com.plataforma.pedidos_api.exception.RecursoNaoEncontradoException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.UUID;

@Service
public class DonoService {

    private final JdbcTemplate jdbc;
    private final PasswordEncoder codificador;
    private final ComercioService comercios;

    public DonoService(JdbcTemplate jdbc, PasswordEncoder codificador, ComercioService comercios) {
        this.jdbc = jdbc;
        this.codificador = codificador;
        this.comercios = comercios;
    }

    @Transactional
    public void cadastrar(CadastroRequest r) {
        String email = r.email().trim().toLowerCase();
        if (jdbc.queryForObject("SELECT count(*) FROM donos WHERE email = ?", Integer.class, email) > 0) {
            throw new ConflitoException("Este e-mail já tem cadastro");
        }
        var comercio = comercios.criar(new ComercioRequest(r.nomeComercio(), r.slug(), null));
        jdbc.update("INSERT INTO donos (id, email, senha_hash, comercio_id) VALUES (?, ?, ?, ?)",
                UUID.randomUUID(), email, codificador.encode(r.senha()), comercio.getId());
    }

    public Map<String, Object> comercioDe(String email) {
        return jdbc.queryForMap("SELECT c.id, c.nome, c.slug FROM donos d "
                + "JOIN comercios c ON c.id = d.comercio_id WHERE d.email = ?", email);
    }

    public UUID comercioId(String email) {
        return (UUID) comercioDe(email).get("id");
    }

    /** Responde 404 para comércio alheio, sem revelar que ele existe. */
    public void exigirDono(String email, UUID comercioId) {
        if (!comercioId(email).equals(comercioId)) {
            throw new RecursoNaoEncontradoException("Não encontrado");
        }
    }
}
