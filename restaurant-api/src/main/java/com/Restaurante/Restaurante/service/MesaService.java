package com.Restaurante.Restaurante.service;

import com.Restaurante.Restaurante.Entity.Mesa;
import com.Restaurante.Restaurante.Entity.Pedido;
import com.Restaurante.Restaurante.repository.MesaRepository;
import com.Restaurante.Restaurante.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesaService {

    private final MesaRepository mesaRepository;
    private final PedidoRepository pedidoRepository;

    public MesaService(MesaRepository mesaRepository, PedidoRepository pedidoRepository) {
        this.mesaRepository = mesaRepository;
        this.pedidoRepository = pedidoRepository;
    }

    public List<Mesa> getAll() {
        return mesaRepository.findAll();
    }

    public Mesa getById(Long id) {
        return mesaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada"));
    }

    public Mesa crearMesa(Mesa mesa) {
        return mesaRepository.save(mesa);
    }

    public Mesa actualizarMesa(Long id, Mesa mesa) {
        Mesa m = getById(id);
        m.setNumero(mesa.getNumero());
        m.setColor(mesa.getColor());
        m.setEstado(mesa.getEstado());
        return mesaRepository.save(m);
    }

    public void eliminarMesa(Long id) {
        mesaRepository.deleteById(id);
    }
}
