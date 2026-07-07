package com.microservicios.Float_Service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "COTIZADOR-SERVICE")
public interface CotizadorCliente {

    @GetMapping("/api/cotizar")
    double calcularCosto(@RequestParam String tipoVehiculo, @RequestParam double km);
}
