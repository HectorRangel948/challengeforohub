package com.alura.forohub.domain.usuario;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;

public record RegistroUsuario(
        @Valid
        @Email
        String login,
        @Valid
        String contrasena
) {
}
