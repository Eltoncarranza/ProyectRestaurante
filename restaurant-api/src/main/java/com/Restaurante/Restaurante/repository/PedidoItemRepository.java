package com.Restaurante.Restaurante.repository;

import com.Restaurante.Restaurante.Entity.PedidoItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoItemRepository extends JpaRepository<PedidoItem, Long> {
}
