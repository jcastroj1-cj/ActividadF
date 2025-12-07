package com.actividadf.app.infrastructure.rest;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.actividadf.app.infrastructure.persistence.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioRest {

    private final UsuarioRepository repo;

    @PostMapping
    public Usuario create(@RequestBody Usuario u){
        return repo.save(u);
    }

    @GetMapping
    public List<Usuario> all(){
        return repo.findAll();
    }
}
