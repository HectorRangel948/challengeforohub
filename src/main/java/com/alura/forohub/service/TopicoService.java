package com.alura.forohub.service;

import com.alura.forohub.domain.topico.DatosListaTopico;
import com.alura.forohub.domain.topico.ValidarTopico;
import com.alura.forohub.domain.topico.Topico;
import com.alura.forohub.domain.topico.TopicoRepository;
import com.alura.forohub.domain.usuario.Usuario;
import com.alura.forohub.domain.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;

@Service
public class TopicoService {
    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    TopicoRepository topicoRepository;

    public Topico crearTopico(ValidarTopico datos){
        Usuario usuario = usuarioRepository.findById(datos.usuario())
                .orElseThrow(()-> new RuntimeException("Usuario no encontrado"));

        Topico topico = new Topico(datos, usuario);
        return topicoRepository.save(topico);

    }

    public void eliminarTopico(ValidarTopico datos) {
        var res = topicoRepository.findById(datos.id());
        if(res!=null){
            topicoRepository.deleteById(datos.id());
        }
    }

    public Page<DatosListaTopico> obtenerTopicos(@PageableDefault(size=10, sort={"nombre"}) Pageable paginacion) {
        return topicoRepository.findAll(paginacion).map(DatosListaTopico::new);
    }

}
