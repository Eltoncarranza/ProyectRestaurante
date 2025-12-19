package com.Restaurante.Restaurante.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Restaurante.Restaurante.Entity.Plato;
import com.Restaurante.Restaurante.repository.PlatoRepository;

@Service
public class PlatoService {

    private final PlatoRepository platoRepository;

    public PlatoService(PlatoRepository platoRepository) {
        this.platoRepository = platoRepository;
    }

    // LISTAR TODOS LOS PLATOS
    public List<Plato> listarPlatos() {
        return platoRepository.findAll();
    }

    // OBTENER POR ID
    public Plato obtenerPlato(Long id) {
        return platoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plato no encontrado"));
    }

    // CREAR
    public Plato crearPlato(Plato plato) {
        return platoRepository.save(plato);
    }

    // ACTUALIZAR
    public Plato actualizarPlato(Long id, Plato plato) {
        Plato existente = platoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plato no encontrado"));

        existente.setNombre(plato.getNombre());
        existente.setDescripcion(plato.getDescripcion());
        existente.setPrecio(plato.getPrecio());
        existente.setDisponible(plato.isDisponible());

        return platoRepository.save(existente);
    }

    // ELIMINAR
    public void eliminarPlato(Long id) {
        if (!platoRepository.existsById(id)) {
            throw new RuntimeException("Plato no encontrado");
        }
        platoRepository.deleteById(id);
    }
}
