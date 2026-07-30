package com.tarjetas.api.producto.dto;

import com.tarjetas.api.producto.TipoProducto;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ProductoRequest(
    Long clienteId,
    TipoProducto tipo,
    String nombre,
    String descripcion,
    BigDecimal montoAsociado,
    BigDecimal tasaInteres,
    Boolean activo,
    LocalDate fechaInicio,
    LocalDate fechaVencimiento
) {}
