package com.microservicios.Float_Service.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class VehiculoDTO {

    private Long id;
    private String marca;
    private String modelo;
    private int anio;

}