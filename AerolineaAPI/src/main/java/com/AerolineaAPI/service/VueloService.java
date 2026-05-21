package com.AerolineaAPI.service;

import com.AerolineaAPI.model.Vuelo;
import com.AerolineaAPI.respository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VueloService {

    private final VueloRepository vueloRepository;

    @Autowired
    public VueloService(VueloRepository vueloRepository) {
        this.vueloRepository = vueloRepository;
    }

    public List<Vuelo> findAll () {
        return vueloRepository.findAll();
    }

    public Vuelo findById (Long id) {
        return vueloRepository.findById(id)
                .orElse(null);
    }

    public Vuelo update (Long id, Vuelo nuevoVuelo) {

        Vuelo existeVuelo = vueloRepository.findById(id).orElse(null);

        if (existeVuelo == null) {
            return null;
        }

        existeVuelo.setId(nuevoVuelo.getId());
        existeVuelo.setDestino(nuevoVuelo.getDestino());
        existeVuelo.setOrigen(nuevoVuelo.getOrigen());
        existeVuelo.setEstado(nuevoVuelo.getEstado());

        return vueloRepository.save(existeVuelo);
    }

    public Vuelo save (Vuelo vuelo) {
        return  vueloRepository.save(vuelo);
    }

    public void delete (Long id) {
        vueloRepository.deleteById(id);
    }
}
