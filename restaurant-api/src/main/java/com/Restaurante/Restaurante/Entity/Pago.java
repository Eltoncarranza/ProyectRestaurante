package com.Restaurante.Restaurante.Entity;

import com.Restaurante.Restaurante.Enum.MetodoPago;
import jakarta.persistence.*;

@Entity
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "mesa_id")
    private Mesa mesa;

    @Enumerated(EnumType.STRING)
    private MetodoPago metodo;

    private Double montoTotal;

    private Double montoEntregado; // solo efectivo
    private Double vuelto; // solo efectivo

    private Long fechaHoraPago;

	public Pago() {
		super();
	}

	public Pago(Mesa mesa, MetodoPago metodo, Double montoTotal, Double montoEntregado, Double vuelto,
			Long fechaHoraPago) {
		super();
		this.mesa = mesa;
		this.metodo = metodo;
		this.montoTotal = montoTotal;
		this.montoEntregado = montoEntregado;
		this.vuelto = vuelto;
		this.fechaHoraPago = fechaHoraPago;
	}

	public Pago(Long id, Mesa mesa, MetodoPago metodo, Double montoTotal, Double montoEntregado, Double vuelto,
			Long fechaHoraPago) {
		super();
		this.id = id;
		this.mesa = mesa;
		this.metodo = metodo;
		this.montoTotal = montoTotal;
		this.montoEntregado = montoEntregado;
		this.vuelto = vuelto;
		this.fechaHoraPago = fechaHoraPago;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Mesa getMesa() {
		return mesa;
	}

	public void setMesa(Mesa mesa) {
		this.mesa = mesa;
	}

	public MetodoPago getMetodo() {
		return metodo;
	}

	public void setMetodo(MetodoPago metodo) {
		this.metodo = metodo;
	}

	public Double getMontoTotal() {
		return montoTotal;
	}

	public void setMontoTotal(Double montoTotal) {
		this.montoTotal = montoTotal;
	}

	public Double getMontoEntregado() {
		return montoEntregado;
	}

	public void setMontoEntregado(Double montoEntregado) {
		this.montoEntregado = montoEntregado;
	}

	public Double getVuelto() {
		return vuelto;
	}

	public void setVuelto(Double vuelto) {
		this.vuelto = vuelto;
	}

	public Long getFechaHoraPago() {
		return fechaHoraPago;
	}

	public void setFechaHoraPago(Long fechaHoraPago) {
		this.fechaHoraPago = fechaHoraPago;
	}
    
    
}


