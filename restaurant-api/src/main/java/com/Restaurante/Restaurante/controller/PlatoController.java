package com.Restaurante.Restaurante.controller;



import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.Restaurante.Restaurante.Entity.Plato;
import com.Restaurante.Restaurante.service.PlatoService;

@RestController
@RequestMapping("/api/platos")
@CrossOrigin
public class PlatoController {

    private final PlatoService platoService;

    public PlatoController(PlatoService platoService) {
        this.platoService = platoService;
    }

    @GetMapping
    public List<Plato> listar() {
        return platoService.listarPlatos();
    }

    @PostMapping
    public Plato crear(@RequestBody Plato plato) {
        return platoService.crearPlato(plato);
    }

    @PutMapping("/{id}")
    public Plato actualizar(@PathVariable Long id, @RequestBody Plato plato) {
        return platoService.actualizarPlato(id, plato);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        platoService.eliminarPlato(id);
    }
}

