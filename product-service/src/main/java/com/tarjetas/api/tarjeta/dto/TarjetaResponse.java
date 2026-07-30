package com.tarjetas.api.tarjeta.dto;

import com.tarjetas.api.tarjeta.EstadoTarjeta;
import com.tarjetas.api.tarjeta.TipoTarjeta;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record TarjetaResponse(
    Long id,
    Long clienteId,
    String numeroTarjeta,
    TipoTarjeta tipo,
    EstadoTarjeta estado,
    String marca,
    BigDecimal limiteCredito,
    BigDecimal saldoDisponible,
    BigDecimal saldoUtilizado,
    LocalDate fechaVencimiento,
    LocalDate fechaEmision,
    LocalDateTime fechaAlta,
    boolean proximaAVencer
) {}
