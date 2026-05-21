package com.AerolineaAPI.controller;


import com.AerolineaAPI.model.Vuelo;
import com.AerolineaAPI.service.VueloService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vuelos")
public class VueloController {

    private final VueloService vueloService;

    public VueloController(VueloService vueloService) {
        this.vueloService = vueloService;
    }

    @GetMapping
    public List<Vuelo> listarVuelos () {
        return vueloService.findAll();
    }

    @PostMapping
    public Vuelo crearVuelo (@Valid @RequestBody Vuelo vuelo) {
        return vueloService.save(vuelo);
    }

    @PutMapping("/{id}")
    public Vuelo actualizarVuelo (@PathVariable Long id, @Valid @RequestBody Vuelo nuevoVuelo) {
        return vueloService.update(id, nuevoVuelo);
    }

    @DeleteMapping("/{id}")
    public void eliminarVuelo (@PathVariable Long id) {
        vueloService.delete(id);
    }

}
