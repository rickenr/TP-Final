package com.tarjetas.api.tarjeta.dto;

import com.tarjetas.api.tarjeta.EstadoTarjeta;
import com.tarjetas.api.tarjeta.TipoTarjeta;
import java.math.BigDecimal;
import java.time.LocalDate;

public record TarjetaRequest(
    Long clienteId,
    String numeroTarjeta,
    TipoTarjeta tipo,
    EstadoTarjeta estado,
    String marca,
    BigDecimal limiteCredito,
    BigDecimal saldoDisponible,
    BigDecimal saldoUtilizado,
    LocalDate fechaVencimiento,
    LocalDate fechaEmision
) {}
