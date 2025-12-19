package com.Restaurante.Restaurante.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.Restaurante.Restaurante.Entity.Mesa;
import com.Restaurante.Restaurante.service.MesaService;

@RestController
@RequestMapping("/api/mesas")
@CrossOrigin
public class MesaController {
    private final MesaService mesaService;

    public MesaController(MesaService mesaService) {
        this.mesaService = mesaService;
    }

    @GetMapping("/mesaDe")
    public List<Mesa> listar() {
        return mesaService.getAll();
    }

    @GetMapping("/{id}")
    public Mesa obtener(@PathVariable Long id) {
        return mesaService.getById(id);
    }

    @PostMapping
    public Mesa crear(@RequestBody Mesa mesa) {
        return mesaService.crearMesa(mesa);
    }

    @PutMapping("/{id}")
    public Mesa actualizar(@PathVariable Long id, @RequestBody Mesa mesa) {
        return mesaService.actualizarMesa(id, mesa);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        mesaService.eliminarMesa(id);
    }
}
