package com.microservicios.Float_Service.controller;

import com.microservicios.Float_Service.client.CotizadorCliente;
import com.microservicios.Float_Service.client.VehiculoCliente;
import com.microservicios.Float_Service.dto.VehiculoDTO;
import com.microservicios.Float_Service.service.FlotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/flotas")
public class FlotaController {

    @Autowired
    private CotizadorCliente cotizadorCliente;

    @Autowired
    private VehiculoCliente vehiculoCliente;

    @GetMapping("/mas-economicos")
    public String CotizarMejorViaje(double km){
        List<VehiculoDTO> vehiculos = vehiculoCliente.obtenerVehiculos();
        double costo = cotizadorCliente.calcularCosto("Auto", km);

        return "el auto gana con costo " + costo;
    }

    private final FlotaService service;

    public FlotaController(FlotaService service) {
        this.service = service;
    }

}