package com.client.api.client;

import com.client.api.client.dto.ClientProductsResponse;
import com.client.api.client.dto.ClientRequest;
import com.client.api.client.dto.ClientResponse;
import com.client.api.exception.ClientNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ClientServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private ProductClient productClient;

    @org.mockito.Spy
    private com.client.api.client.mapper.ClientMapper clientMapper = new com.client.api.client.mapper.ClientMapper();

    @InjectMocks
    private ClientService clientService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnAllClients() {
        Client client = new Client();
        client.setId(1L);
        client.setNombre("Juan");
        client.setApellidoORazonSocial("Perez");
        
        when(clientRepository.findAll()).thenReturn(List.of(client));

        List<ClientResponse> response = clientService.getClients();

        assertThat(response).hasSize(1);
        assertThat(response.get(0).nombre()).isEqualTo("Juan");
        verify(clientRepository, times(1)).findAll();
    }

    @Test
    void shouldFindClientById() {
        Client client = new Client();
        client.setId(1L);
        client.setNombre("Juan");

        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));

        ClientResponse response = clientService.getClientById(1L);

        assertThat(response.nombre()).isEqualTo("Juan");
        verify(clientRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenClientNotFound() {
        when(clientRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ClientNotFoundException.class, () -> clientService.getClientById(1L));
        verify(clientRepository, times(1)).findById(1L);
    }

    @Test
    void shouldAddClient() {
        ClientRequest request = new ClientRequest("Juan", "Perez", "12345678", "Calle 123", "123456", "juan@test.com", "FISICA", 0.0, LocalDate.now(), true);
        Client savedClient = new Client();
        savedClient.setId(1L);
        savedClient.setNombre("Juan");

        when(clientRepository.save(any(Client.class))).thenReturn(savedClient);

        ClientResponse response = clientService.addClient(request);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.nombre()).isEqualTo("Juan");
        verify(clientRepository, times(1)).save(any(Client.class));
    }

    @Test
    void shouldGetClientProductsConsolidated() {
        Client client = new Client();
        client.setId(1L);
        client.setNombre("Juan");

        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));
        when(productClient.getProductosByCliente(1L)).thenReturn(Collections.singletonList("Producto1"));
        when(productClient.getTarjetasByCliente(1L)).thenReturn(Collections.singletonList("Tarjeta1"));
        when(productClient.getPrestamosByCliente(1L)).thenReturn(Collections.singletonList("Prestamo1"));
        when(productClient.getInversionesByCliente(1L)).thenReturn(Collections.singletonList("Inversion1"));

        ClientProductsResponse response = clientService.getClientProducts(1L);

        assertThat(response.cliente().nombre()).isEqualTo("Juan");
        assertThat(response.productos()).hasSize(1);
        assertThat(response.tarjetas()).hasSize(1);
        assertThat(response.prestamos()).hasSize(1);
        assertThat(response.inversiones()).hasSize(1);
    }
}
