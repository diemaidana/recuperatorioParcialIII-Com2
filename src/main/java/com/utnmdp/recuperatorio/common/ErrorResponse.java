package com.utnmdp.recuperatorio.common;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timestamp,
        String message
) {
}
