package com.Restaurante.Restaurante.dto;

import java.util.List;

public class PedidoDTO {

    private Long id;
    private Long mesaId;
    private boolean pedidoListo;
    private Double total;
    private List<PedidoItemDTO> items;

    public PedidoDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getMesaId() { return mesaId; }
    public void setMesaId(Long mesaId) { this.mesaId = mesaId; }

    public boolean isPedidoListo() { return pedidoListo; }
    public void setPedidoListo(boolean pedidoListo) {
        this.pedidoListo = pedidoListo;
    }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public List<PedidoItemDTO> getItems() { return items; }
    public void setItems(List<PedidoItemDTO> items) {
        this.items = items;
    }
}
