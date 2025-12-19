package com.Restaurante.Restaurante.controller;

import com.Restaurante.Restaurante.Entity.Pedido;
import com.Restaurante.Restaurante.service.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // GET /api/pedidos
    @GetMapping
    public List<Pedido> listar() {
        return pedidoService.listarPedidos();
    }

    // GET /api/pedidos/{id}
    @GetMapping("/{id}")
    public Pedido obtener(@PathVariable Long id) {
        return pedidoService.obtenerPedido(id);
    }

    // POST /api/pedidos/mesa/{mesaId}
    @PostMapping("/mesa/{mesaId}")
    public Pedido crearPedido(
            @PathVariable Long mesaId,
            @RequestBody Pedido pedido
    ) {
        return pedidoService.crearPedido(mesaId, pedido);
    }

    // PUT /api/pedidos/{id}/listo
    @PutMapping("/{id}/listo")
    public Pedido marcarListo(@PathVariable Long id) {
        return pedidoService.marcarPedidoListo(id);
    }
}
