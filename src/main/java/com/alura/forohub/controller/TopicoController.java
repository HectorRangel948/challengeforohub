package com.alura.forohub.controller;

import com.alura.forohub.domain.topico.DatosListaTopico;
import com.alura.forohub.domain.topico.Topico;
import com.alura.forohub.domain.topico.TopicoRepository;
import com.alura.forohub.domain.topico.ValidarTopico;
import com.alura.forohub.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    TopicoService topicoService;

    @PostMapping
    @Transactional
    public ResponseEntity crearTopico(@RequestBody @Valid ValidarTopico datos){
        topicoService.crearTopico(datos);
        return ResponseEntity.created(null).body(datos);
    }

    @DeleteMapping
    @Transactional
    public ResponseEntity eliminarTopico(@RequestBody @Valid ValidarTopico datos){
        topicoService.eliminarTopico(datos);
        return ResponseEntity.ok("Se eliminó el tópico con id: "+datos.id());
    }

    @GetMapping
    public ResponseEntity obtenerTopicos(Pageable paginacion){
        return ResponseEntity.ok(topicoService.obtenerTopicos(paginacion));
    }

    @PutMapping
    public ResponseEntity actualizarTopico(@RequestBody @Valid ValidarTopico datos){
        return ResponseEntity.ok(topicoService.crearTopico(datos));
    }

}