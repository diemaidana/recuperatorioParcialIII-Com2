package com.utnmdp.recuperatorio.features.socios.dtos;

public record SocioResponseDTO(
        Long id,
        String nombreApellido,
        String dni,
        Integer puntosAcumulados,
        Boolean vip,
        Boolean activo
) {
}
