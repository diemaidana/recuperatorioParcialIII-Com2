package com.utnmdp.recuperatorio.features.canjes.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CanjeRequestDTO(
        @NotNull(message = "El id de socio es obligatorio.")
        @Positive(message = "El id de socio no puede ser cero ni negativo.")
        Long socioId,

        @NotNull(message = "El id de premio es obligatorio.")
        @Positive(message = "El id de premio no puede ser cero ni negativo.")
        Long premioId
) {
}
