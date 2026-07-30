package com.client.api.client;

import com.client.api.client.dto.ClientProductsResponse;
import com.client.api.client.dto.ClientRequest;
import com.client.api.client.dto.ClientResponse;
import com.client.api.client.mapper.ClientMapper;
import com.client.api.exception.ClientNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final ProductClient productClient;
    private final ClientMapper clientMapper;

    public ClientService(ClientRepository clientRepository, ProductClient productClient, ClientMapper clientMapper) {
        this.clientRepository = clientRepository;
        this.productClient = productClient;
        this.clientMapper = clientMapper;
    }

    @Transactional(readOnly = true)
    public List<ClientResponse> getClients() {
        return clientRepository.findAll()
            .stream()
            .map(clientMapper::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public ClientResponse getClientById(Long id) {
        return clientMapper.toResponse(getClientEntity(id));
    }

    @Transactional
    public ClientResponse addClient(ClientRequest request) {
        Client client = clientMapper.toEntity(request);
        return clientMapper.toResponse(clientRepository.save(client));
    }

    @Transactional
    public ClientResponse updateClient(Long id, ClientRequest request) {
        Client client = getClientEntity(id);
        clientMapper.updateEntity(client, request);
        return clientMapper.toResponse(clientRepository.save(client));
    }

    @Transactional
    public void deleteById(Long id) {
        Client client = getClientEntity(id);
        clientRepository.delete(client);
    }

    @Transactional(readOnly = true)
    public Client getClientEntity(Long id) {
        return clientRepository.findById(id)
            .orElseThrow(() -> new ClientNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public ClientProductsResponse getClientProducts(Long id) {
        ClientResponse clientResponse = getClientById(id);
        List<Object> productos = productClient.getProductosByCliente(id);
        List<Object> tarjetas = productClient.getTarjetasByCliente(id);
        List<Object> prestamos = productClient.getPrestamosByCliente(id);
        List<Object> inversiones = productClient.getInversionesByCliente(id);
        return new ClientProductsResponse(clientResponse, productos, tarjetas, prestamos, inversiones);
    }
}

