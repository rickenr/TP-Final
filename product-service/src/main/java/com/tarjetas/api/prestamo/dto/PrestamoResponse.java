package com.tarjetas.api.prestamo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PrestamoResponse(
    Long id,
    Long clienteId,
    BigDecimal montoOriginal,
    BigDecimal saldoPendiente,
    BigDecimal tasaInteres,
    Integer plazoMeses,
    String estado,
    LocalDate fechaAlta
) {}
