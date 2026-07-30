package com.client.api.client.dto;

import java.util.List;

public record ClientProductsResponse(
    ClientResponse cliente,
    List<Object> productos,
    List<Object> tarjetas,
    List<Object> prestamos,
    List<Object> inversiones
) {
}
