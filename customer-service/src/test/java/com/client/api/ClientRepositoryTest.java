package com.client.api;

import com.client.api.client.Client;
import com.client.api.client.ClientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class ClientRepositoryTest {

    @Autowired
    private ClientRepository clientRepository;

    @Test
    void debeGuardarCliente() {
        Client client = new Client();
        client.setNombre("Carlos");
        client.setApellidoORazonSocial("Perez");
        client.setDocumentoOCuit("20334455669");
        client.setEmail("carlos@test.com");
        client.setFechaAlta(LocalDate.now());
        client.setActivo(true);

        Client guardado = clientRepository.save(client);

        assertThat(guardado.getId()).isNotNull();
        assertThat(guardado.getNombre()).isEqualTo("Carlos");
    }
}
