package com.AerolineaAPI.controller;


import com.AerolineaAPI.model.Pasajero;
import com.AerolineaAPI.service.PasajeroService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pasajeros")
public class PasajeroController {

    private final PasajeroService pasajeroService;

    public PasajeroController(PasajeroService pasajeroService) {
        this.pasajeroService = pasajeroService;
    }

    @GetMapping
    public List<Pasajero> findAll () {
        return pasajeroService.findAll();
    }

    @PostMapping
    public Pasajero crearPasajero (@Valid  @RequestBody Pasajero pasajero) {
        return pasajeroService.save(pasajero);
    }

    @PutMapping("/{id}")
    public Pasajero actualizar (@PathVariable Long id, @Valid @RequestBody Pasajero nuevoPasajero) {
        return pasajeroService.update(id, nuevoPasajero);
    }

    @DeleteMapping("/{id}")
    public void eliminarPasajero (@PathVariable Long id) {
        pasajeroService.delete(id);
    }
}
