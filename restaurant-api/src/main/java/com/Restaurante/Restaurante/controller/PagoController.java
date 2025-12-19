package com.Restaurante.Restaurante.controller;

import org.springframework.web.bind.annotation.*;

import com.Restaurante.Restaurante.Entity.Pago;
import com.Restaurante.Restaurante.Enum.MetodoPago;
import com.Restaurante.Restaurante.service.PagoService;

@RestController
@RequestMapping("/api/pagos")
@CrossOrigin
public class PagoController {

    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @PostMapping("/mesa/{mesaId}")
    public Pago pagar(
            @PathVariable Long mesaId,
            @RequestParam Double montoEntregado,
            @RequestParam MetodoPago metodo
    ) {
        return pagoService.pagar(mesaId, montoEntregado, metodo);
    }
}
