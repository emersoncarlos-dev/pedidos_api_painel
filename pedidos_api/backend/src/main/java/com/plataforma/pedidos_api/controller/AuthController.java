package com.plataforma.pedidos_api.controller;

import com.plataforma.pedidos_api.dto.CadastroRequest;
import com.plataforma.pedidos_api.service.DonoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final DonoService donos;

    public AuthController(DonoService donos) {
        this.donos = donos;
    }

    @PostMapping("/cadastro")
    @ResponseStatus(HttpStatus.CREATED)
    public void cadastrar(@Valid @RequestBody CadastroRequest request) {
        donos.cadastrar(request);
    }

    @GetMapping("/eu")
    public Map<String, Object> eu(Authentication auth) {
        return donos.comercioDe(auth.getName());
    }
}
