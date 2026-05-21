package com.AerolineaAPI.service;

import com.AerolineaAPI.model.Pasajero;
import com.AerolineaAPI.respository.PasajeroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PasajeroService {

    private final PasajeroRepository pasajeroRepository;

    @Autowired
    public PasajeroService(PasajeroRepository pasajeroRepository) {
        this.pasajeroRepository = pasajeroRepository;
    }

    public List<Pasajero> findAll () {
        return pasajeroRepository.findAll();
    }

    public Pasajero findById (Long id) {
        return pasajeroRepository.findById(id).orElse(null);
    }

    public Pasajero save (Pasajero pasajero) {
        return pasajeroRepository.save(pasajero);
    }

    public Pasajero update (Long id, Pasajero nuevoPasajero) {

        Pasajero existePasajero = pasajeroRepository.findById(id).orElse(null);

        if (existePasajero == null) {
            return null;
        }

        existePasajero.setNombre(nuevoPasajero.getNombre());
        existePasajero.setApellido(nuevoPasajero.getApellido());
        existePasajero.setDocumento(nuevoPasajero.getDocumento());
        existePasajero.setEmail(nuevoPasajero.getEmail());

        return pasajeroRepository.save(existePasajero);
    }

    public void delete (Long id) {
        pasajeroRepository.deleteById(id);
    }
}
