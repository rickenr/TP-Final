package com.tarjetas.api.prestamo;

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
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clienteId;
    private BigDecimal montoOriginal;
    private BigDecimal saldoPendiente;
    private BigDecimal tasaInteres;
    private Integer plazoMeses;
    private String estado; // ACTIVO, PAGADO, EN_MORA
    private LocalDate fechaAlta;
}
