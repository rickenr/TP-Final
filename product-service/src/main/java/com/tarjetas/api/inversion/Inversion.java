package com.tarjetas.api.inversion;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Inversion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clienteId;
    private BigDecimal montoInvertido;
    private String tipoInversion; // e.g., PLAZO_FIJO, ACCIONES, CRYPTO
    private BigDecimal rendimiento; // tasa de rendimiento/interés
    private LocalDate fechaInicio;
    private LocalDate fechaVencimiento;
    private String estado; // ACTIVA, LIQUIDADA
}
