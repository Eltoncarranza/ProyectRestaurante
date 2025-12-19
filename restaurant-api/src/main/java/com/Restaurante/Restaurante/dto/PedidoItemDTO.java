package com.Restaurante.Restaurante.dto;

public class PedidoItemDTO {

    private Long platoId;
    private String nombrePlato;
    private int cantidad;
    private Double totalItem;

    public PedidoItemDTO() {}

    public Long getPlatoId() { return platoId; }
    public void setPlatoId(Long platoId) { this.platoId = platoId; }

    public String getNombrePlato() { return nombrePlato; }
    public void setNombrePlato(String nombrePlato) {
        this.nombrePlato = nombrePlato;
    }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public Double getTotalItem() { return totalItem; }
    public void setTotalItem(Double totalItem) {
        this.totalItem = totalItem;
    }
}
