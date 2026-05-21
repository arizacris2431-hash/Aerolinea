package com.AerolineaAPI.controller;


import com.AerolineaAPI.dto.ReservaRequestDTO;
import com.AerolineaAPI.dto.ReservaResponseDTO;

import com.AerolineaAPI.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping
    public List<ReservaResponseDTO> findAll () {
        return reservaService.findAll();
    }

    @PostMapping
    public ReservaResponseDTO crearPasajero (@Valid @RequestBody ReservaRequestDTO reservaDTO) {
        return reservaService.save(reservaDTO);
    }

    @PutMapping("/{id}")
    public ReservaResponseDTO actualizar (@PathVariable Long id, @Valid @RequestBody ReservaRequestDTO reservaDTO) {
        return reservaService.update(id, reservaDTO);
    }

    @DeleteMapping("/{id}")
    public void eliminarReserva (@PathVariable Long id) {
        reservaService.delete(id);
    }
}
