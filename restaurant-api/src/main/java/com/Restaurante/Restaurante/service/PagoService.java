package com.Restaurante.Restaurante.service;

import com.Restaurante.Restaurante.Entity.*;
import com.Restaurante.Restaurante.Enum.MetodoPago;
import com.Restaurante.Restaurante.repository.*;
import org.springframework.stereotype.Service;

@Service
public class PagoService {

    private final PagoRepository pagoRepository;
    private final MesaRepository mesaRepository;

    public PagoService(PagoRepository pagoRepository, MesaRepository mesaRepository) {
        this.pagoRepository = pagoRepository;
        this.mesaRepository = mesaRepository;
    }

    public Pago pagar(Long mesaId, Double montoEntregado, MetodoPago metodo) {

        Mesa mesa = mesaRepository.findById(mesaId)
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada"));

        Pedido pedido = mesa.getPedidoActual();

        if (pedido == null) {
            throw new RuntimeException("La mesa no tiene pedido activo");
        }

        double total = pedido.calcularTotal();

        Pago pago = new Pago();
        pago.setMesa(mesa);
        pago.setMontoTotal(total);
        pago.setMontoEntregado(montoEntregado);
        pago.setVuelto(montoEntregado - total);
        pago.setMetodo(metodo);
        pago.setFechaHoraPago(System.currentTimeMillis());

        // liberar mesa
        mesa.setPedidoActual(null);
        mesaRepository.save(mesa);

        return pagoRepository.save(pago);
    }
}
