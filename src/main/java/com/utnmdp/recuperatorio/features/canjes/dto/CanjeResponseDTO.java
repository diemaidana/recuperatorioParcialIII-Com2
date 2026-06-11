package com.utnmdp.recuperatorio.features.canjes.dto;

import com.utnmdp.recuperatorio.features.canjes.EstadoCanje;

public record CanjeResponseDTO(
        Long id,
        Integer puntosUtilizados,
        EstadoCanje estado,
        String nombreSocio,
        String nombrePremio
) {
}
