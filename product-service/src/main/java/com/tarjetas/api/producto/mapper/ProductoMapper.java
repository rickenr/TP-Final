package com.tarjetas.api.producto.mapper;

import com.tarjetas.api.producto.Producto;
import com.tarjetas.api.producto.dto.ProductoRequest;
import com.tarjetas.api.producto.dto.ProductoResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class ProductoMapper {

    public ProductoResponse toResponse(Producto entity) {
        if (entity == null) return null;
        return new ProductoResponse(
            entity.getId(),
            entity.getClienteId(),
            entity.getTipo(),
            entity.getNombre(),
            entity.getDescripcion(),
            entity.getMontoAsociado(),
            entity.getTasaInteres(),
            entity.isActivo(),
            entity.getFechaInicio(),
            entity.getFechaVencimiento(),
            entity.getFechaAlta(),
            entity.estaVigente()
        );
    }

    public Producto toEntity(ProductoRequest request) {
        if (request == null) return null;
        Producto entity = new Producto();
        updateEntity(entity, request);
        entity.setFechaAlta(LocalDateTime.now());
        return entity;
    }

    public void updateEntity(Producto entity, ProductoRequest request) {
        if (entity == null || request == null) return;
        entity.setClienteId(request.clienteId());
        entity.setTipo(request.tipo());
        entity.setNombre(request.nombre());
        entity.setDescripcion(request.descripcion());
        entity.setMontoAsociado(request.montoAsociado());
        entity.setTasaInteres(request.tasaInteres());
        entity.setActivo(request.activo() == null ? true : request.activo());
        entity.setFechaInicio(request.fechaInicio() == null ? LocalDate.now() : request.fechaInicio());
        entity.setFechaVencimiento(request.fechaVencimiento());
    }
}
