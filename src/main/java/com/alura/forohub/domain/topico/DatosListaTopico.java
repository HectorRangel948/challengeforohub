package com.alura.forohub.domain.topico;

import com.alura.forohub.domain.usuario.Usuario;

import java.time.LocalDateTime;

public record DatosListaTopico(
    String titulo,
    String mensaje,
    LocalDateTime fechaCreacion

) {
    public DatosListaTopico(Topico topico){
        this(
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion()
        );
    }
}
