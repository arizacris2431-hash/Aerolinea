package com.AerolineaAPI.service;


import com.AerolineaAPI.dto.ReservaRequestDTO;
import com.AerolineaAPI.dto.ReservaResponseDTO;
import com.AerolineaAPI.model.Pasajero;
import com.AerolineaAPI.model.Reserva;
import com.AerolineaAPI.model.Vuelo;
import com.AerolineaAPI.respository.PasajeroRepository;
import com.AerolineaAPI.respository.ReservaRepository;
import com.AerolineaAPI.respository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static com.AerolineaAPI.dto.ReservaResponseDTO.aDTO;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final PasajeroRepository pasajeroRepository;
    private final VueloRepository vueloRepository;

    @Autowired
    public ReservaService(ReservaRepository reservaRepository, PasajeroRepository pasajeroRepository, VueloRepository vueloRepository) {
        this.reservaRepository = reservaRepository;
        this.pasajeroRepository = pasajeroRepository;
        this.vueloRepository = vueloRepository;
    }


    public List<ReservaResponseDTO> findAll () {
        List<Reserva> listReservas = reservaRepository.findAll();

        return listReservas.stream()
                .map(reserva -> aDTO(reserva))
                .collect(Collectors.toList());
    }

    public ReservaResponseDTO findById (Long id) {
        Reserva existeReserva = reservaRepository.findById(id).orElseThrow(()->new RuntimeException("La reserva no existe"));
        return aDTO(existeReserva);
    }

    public ReservaResponseDTO save (ReservaRequestDTO reservaDTO) {

        Pasajero buscarPasajero = pasajeroRepository.findById(reservaDTO.getPasajeroId()).orElseThrow(()->new RuntimeException("El pasajero no existe"));

        Vuelo buscarvuelo = vueloRepository.findById(reservaDTO.getVueloId()).orElseThrow(()->new RuntimeException("El vuelo no existe"));

        Reserva reserva = new Reserva();

        reserva.setFechaReserva(reservaDTO.getFechaReserva());
        reserva.setClase(reservaDTO.getClase());
        reserva.setPasajero(buscarPasajero);
        reserva.setVuelo(buscarvuelo);

        Reserva guardarReserva = reservaRepository.save(reserva);

        return ReservaResponseDTO.aDTO(guardarReserva);
    }

    public ReservaResponseDTO update (Long id, ReservaRequestDTO nuevaReserva) {

        Reserva existeReserva = reservaRepository.findById(id).orElseThrow(()->new RuntimeException("La reserva no existe"));

        Pasajero buscarPasajero = pasajeroRepository.findById(nuevaReserva.getPasajeroId()).orElseThrow(()->new RuntimeException("El pasajero no existe"));
        Vuelo buscarvuelo = vueloRepository.findById(nuevaReserva.getVueloId()).orElseThrow(()->new RuntimeException("El vuelo no existe"));

        existeReserva.setFechaReserva(nuevaReserva.getFechaReserva());
        existeReserva.setClase(nuevaReserva.getClase());
        existeReserva.setPasajero(buscarPasajero);
        existeReserva.setVuelo(buscarvuelo);

        Reserva guardarDB = reservaRepository.save(existeReserva);

        return ReservaResponseDTO.aDTO(guardarDB);
    }

    public void delete (Long id) {

        Reserva reserva = reservaRepository.findById(id).orElseThrow(()->new RuntimeException("La reserva no existe"));
        reservaRepository.deleteById(reserva.getId());

    }
}
