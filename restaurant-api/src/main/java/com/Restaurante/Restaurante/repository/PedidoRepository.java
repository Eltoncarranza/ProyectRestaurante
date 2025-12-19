package com.Restaurante.Restaurante.repository;

import com.Restaurante.Restaurante.Entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByMesaId(Long mesaId);
}
