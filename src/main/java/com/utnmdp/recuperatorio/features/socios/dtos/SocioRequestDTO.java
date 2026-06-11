package com.utnmdp.recuperatorio.features.socios.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record SocioRequestDTO(
        @NotBlank(message = "El nombre y apellido son obligatorios.")
        String nombreApellido,

        @NotBlank(message = "El DNI es obligatorio")
        String dni,

        @NotNull(message = "Los puntos acumulados son obligatorios.")
        @PositiveOrZero(message = "Los puntos acumulados deben ser 0 o mas.")
        Integer puntosAcumulados
) {
}
