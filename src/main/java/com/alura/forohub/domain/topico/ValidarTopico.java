package com.alura.forohub.domain.topico;

import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public record ValidarTopico(
        @Valid
        Long id,
        @Valid
        String titulo,
        @Valid
        String mensaje,
        @Valid
        @DateTimeFormat
        LocalDateTime fechaCreacion,
        @Valid
        Long usuario
) {
}
