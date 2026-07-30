package com.tarjetas.api.inversion.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record InversionRequest(
    Long clienteId,
    BigDecimal montoInvertido,
    String tipoInversion,
    BigDecimal rendimiento,
    String estado,
    LocalDate fechaInicio,
    LocalDate fechaVencimiento
) {}
