package com.utnmdp.recuperatorio.features.canjes.dto;

import com.utnmdp.recuperatorio.features.canjes.EstadoCanje;

public record CanjeDevolucionResponseDTO(
        Long id,
        Integer puntosDevueltos,
        EstadoCanje estado,
        String nombreSocio,
        String nombrePremio
) {
}
