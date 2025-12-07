package com.actividadf.app.infrastructure.rest;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.actividadf.app.infrastructure.persistence.*;

import java.util.List;

@RestController
@RequestMapping("/gastos")
@RequiredArgsConstructor
public class GastoRest {

    private final GastoRepository repo;

    @PostMapping
    public Gasto create(@RequestBody Gasto g){
        return repo.save(g);
    }

    @GetMapping
    public List<Gasto> all(){
        return repo.findAll();
    }
}
