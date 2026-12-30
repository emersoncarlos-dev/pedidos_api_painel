package com.plataforma.pedidos_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CadastroRequest(
        @NotBlank @Email String email,
        @NotBlank @Size(min = 8, max = 72) String senha,
        @NotBlank String nomeComercio,
        @NotBlank @Pattern(regexp = "^[a-z0-9]+(-[a-z0-9]+)*$",
                message = "use letras minúsculas, números e hífens") String slug
) {}
