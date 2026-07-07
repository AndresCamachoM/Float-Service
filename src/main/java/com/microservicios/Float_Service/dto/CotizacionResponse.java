package com.microservicios.Float_Service.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CotizacionResponse {

    private String tipoVehiculo;
    private double distancia;
    private double costo;

}