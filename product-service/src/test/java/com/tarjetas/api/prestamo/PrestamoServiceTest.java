package com.tarjetas.api.prestamo;

import com.tarjetas.api.prestamo.dto.PrestamoRequest;
import com.tarjetas.api.prestamo.dto.PrestamoResponse;
import com.tarjetas.api.prestamo.mapper.PrestamoMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PrestamoServiceTest {

    @Mock
    private PrestamoRepository prestamoRepository;

    @Spy
    private PrestamoMapper prestamoMapper = new PrestamoMapper();

    @InjectMocks
    private PrestamoService prestamoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnAllPrestamos() {
        Prestamo prestamo = new Prestamo();
        prestamo.setId(1L);
        prestamo.setMontoOriginal(new BigDecimal("1000.00"));

        when(prestamoRepository.findAll()).thenReturn(List.of(prestamo));

        List<PrestamoResponse> result = prestamoService.getPrestamos();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).montoOriginal()).isEqualTo(new BigDecimal("1000.00"));
    }

    @Test
    void shouldFindPrestamoByCliente() {
        Prestamo prestamo = new Prestamo();
        prestamo.setClienteId(10L);
        prestamo.setMontoOriginal(new BigDecimal("1000.00"));

        when(prestamoRepository.findByClienteId(10L)).thenReturn(List.of(prestamo));

        List<PrestamoResponse> result = prestamoService.getPrestamosByCliente(10L);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).clienteId()).isEqualTo(10L);
    }

    @Test
    void shouldAddPrestamo() {
        PrestamoRequest request = new PrestamoRequest(1L, new BigDecimal("500.00"), new BigDecimal("500.00"), new BigDecimal("10.0"), 12, "ACTIVO", null);
        Prestamo prestamo = new Prestamo();
        prestamo.setMontoOriginal(new BigDecimal("500.00"));

        when(prestamoRepository.save(any(Prestamo.class))).thenReturn(prestamo);

        PrestamoResponse result = prestamoService.addPrestamo(request);

        assertThat(result.montoOriginal()).isEqualTo(new BigDecimal("500.00"));
    }
}
