package com.client.api.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/productos/cliente/{clienteId}")
    List<Object> getProductosByCliente(@PathVariable("clienteId") Long clienteId);

    @GetMapping("/tarjetas/cliente/{clienteId}")
    List<Object> getTarjetasByCliente(@PathVariable("clienteId") Long clienteId);

    @GetMapping("/prestamos/cliente/{clienteId}")
    List<Object> getPrestamosByCliente(@PathVariable("clienteId") Long clienteId);

    @GetMapping("/inversiones/cliente/{clienteId}")
    List<Object> getInversionesByCliente(@PathVariable("clienteId") Long clienteId);
}
