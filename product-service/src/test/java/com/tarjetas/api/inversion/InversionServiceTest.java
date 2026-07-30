package com.tarjetas.api.inversion;

import com.tarjetas.api.inversion.dto.InversionRequest;
import com.tarjetas.api.inversion.dto.InversionResponse;
import com.tarjetas.api.inversion.mapper.InversionMapper;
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

class InversionServiceTest {

    @Mock
    private InversionRepository inversionRepository;

    @Spy
    private InversionMapper inversionMapper = new InversionMapper();

    @InjectMocks
    private InversionService inversionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnAllInversiones() {
        Inversion inversion = new Inversion();
        inversion.setId(1L);
        inversion.setMontoInvertido(new BigDecimal("20000.00"));

        when(inversionRepository.findAll()).thenReturn(List.of(inversion));

        List<InversionResponse> result = inversionService.getInversiones();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).montoInvertido()).isEqualTo(new BigDecimal("20000.00"));
    }

    @Test
    void shouldFindInversionByCliente() {
        Inversion inversion = new Inversion();
        inversion.setClienteId(5L);
        inversion.setMontoInvertido(new BigDecimal("20000.00"));

        when(inversionRepository.findByClienteId(5L)).thenReturn(List.of(inversion));

        List<InversionResponse> result = inversionService.getInversionesByCliente(5L);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).clienteId()).isEqualTo(5L);
    }

    @Test
    void shouldAddInversion() {
        InversionRequest request = new InversionRequest(1L, new BigDecimal("15000.00"), "PLAZO_FIJO", new BigDecimal("45.0"), "ACTIVA", null, null);
        Inversion inversion = new Inversion();
        inversion.setMontoInvertido(new BigDecimal("15000.00"));

        when(inversionRepository.save(any(Inversion.class))).thenReturn(inversion);

        InversionResponse result = inversionService.addInversion(request);

        assertThat(result.montoInvertido()).isEqualTo(new BigDecimal("15000.00"));
    }
}
