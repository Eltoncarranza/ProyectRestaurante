package com.Restaurante.Restaurante.service;

import com.Restaurante.Restaurante.Entity.*;
import com.Restaurante.Restaurante.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final MesaRepository mesaRepository;

    public PedidoService(PedidoRepository pedidoRepository, MesaRepository mesaRepository) {
        this.pedidoRepository = pedidoRepository;
        this.mesaRepository = mesaRepository;
    }

    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    public Pedido obtenerPedido(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
    }

    public Pedido crearPedido(Long mesaId, Pedido pedido) {
        Mesa mesa = mesaRepository.findById(mesaId)
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada"));

        pedido.setMesa(mesa);
        pedido.setFechaHoraCreacion(System.currentTimeMillis());
        pedido.setPedidoListo(false);

        Pedido guardado = pedidoRepository.save(pedido);

        // 🔴 AQUÍ ESTÁ LA CLAVE
        mesa.setPedidoActual(guardado);
        mesaRepository.save(mesa);

        return guardado;
    }

    public Pedido marcarPedidoListo(Long pedidoId) {
        Pedido pedido = obtenerPedido(pedidoId);
        pedido.setPedidoListo(true);
        pedido.setFechaHoraListo(System.currentTimeMillis());
        return pedidoRepository.save(pedido);
    }
}
