package com.tarjetas.api.producto;

import com.tarjetas.api.producto.dto.ProductoRequest;
import com.tarjetas.api.producto.dto.ProductoResponse;
import com.tarjetas.api.producto.mapper.ProductoMapper;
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

class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @Spy
    private ProductoMapper productoMapper = new ProductoMapper();

    @InjectMocks
    private ProductoService productoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnAllProductos() {
        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Caja de Ahorro");
        producto.setTipo(TipoProducto.CAJA_AHORRO);

        when(productoRepository.findAll()).thenReturn(List.of(producto));

        List<ProductoResponse> result = productoService.getProductos();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).nombre()).isEqualTo("Caja de Ahorro");
    }

    @Test
    void shouldFindProductoByCliente() {
        Producto producto = new Producto();
        producto.setClienteId(3L);
        producto.setNombre("Caja de Ahorro");
        producto.setTipo(TipoProducto.CAJA_AHORRO);

        when(productoRepository.findByClienteId(3L)).thenReturn(List.of(producto));

        List<ProductoResponse> result = productoService.getProductosByCliente(3L);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).clienteId()).isEqualTo(3L);
    }

    @Test
    void shouldAddProducto() {
        ProductoRequest request = new ProductoRequest(1L, TipoProducto.CAJA_AHORRO, "Cuenta Corriente", "Desc", new BigDecimal("100.00"), new BigDecimal("1.0"), true, null, null);
        Producto producto = new Producto();
        producto.setNombre("Cuenta Corriente");
        producto.setTipo(TipoProducto.CUENTA_CORRIENTE);

        when(productoRepository.save(any(Producto.class))).thenReturn(producto);

        ProductoResponse result = productoService.addProducto(request);

        assertThat(result.nombre()).isEqualTo("Cuenta Corriente");
    }
}
