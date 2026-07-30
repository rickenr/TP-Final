package com.client.api.client.mapper;

import com.client.api.client.Client;
import com.client.api.client.dto.ClientRequest;
import com.client.api.client.dto.ClientResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ClientMapper {

    public ClientResponse toResponse(Client client) {
        if (client == null) {
            return null;
        }
        return new ClientResponse(
            client.getId(),
            client.getNombre(),
            client.getApellidoORazonSocial(),
            client.getDocumentoOCuit(),
            client.getDireccion(),
            client.getTelefono(),
            client.getEmail(),
            client.getTipoCliente(),
            client.getActivo(),
            client.getSaldoPendiente(),
            client.getFechaAlta(),
            0
        );
    }

    public Client toEntity(ClientRequest request) {
        if (request == null) {
            return null;
        }
        Client client = new Client();
        updateEntity(client, request);
        return client;
    }

    public void updateEntity(Client client, ClientRequest request) {
        if (request == null || client == null) {
            return;
        }
        client.setNombre(request.nombre());
        client.setApellidoORazonSocial(request.apellidoORazonSocial());
        client.setDocumentoOCuit(request.documentoOCuit());
        client.setDireccion(request.direccion());
        client.setTelefono(request.telefono());
        client.setEmail(request.email());
        client.setTipoCliente(request.tipoCliente());
        client.setSaldoPendiente(request.saldoPendiente() == null ? 0.0 : request.saldoPendiente());
        client.setFechaAlta(request.fechaAlta() == null ? LocalDate.now() : request.fechaAlta());
        client.setActivo(request.activo() == null ? true : request.activo());
    }
}
