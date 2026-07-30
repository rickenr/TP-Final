package com.tarjetas.api.prestamo.mapper;

import com.tarjetas.api.prestamo.Prestamo;
import com.tarjetas.api.prestamo.dto.PrestamoRequest;
import com.tarjetas.api.prestamo.dto.PrestamoResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class PrestamoMapper {

    public PrestamoResponse toResponse(Prestamo entity) {
        if (entity == null) return null;
        return new PrestamoResponse(
            entity.getId(),
            entity.getClienteId(),
            entity.getMontoOriginal(),
            entity.getSaldoPendiente(),
            entity.getTasaInteres(),
            entity.getPlazoMeses(),
            entity.getEstado(),
            entity.getFechaAlta()
        );
    }

    public Prestamo toEntity(PrestamoRequest request) {
        if (request == null) return null;
        Prestamo entity = new Prestamo();
        updateEntity(entity, request);
        return entity;
    }

    public void updateEntity(Prestamo entity, PrestamoRequest request) {
        if (entity == null || request == null) return;
        entity.setClienteId(request.clienteId());
        entity.setMontoOriginal(request.montoOriginal());
        entity.setSaldoPendiente(request.saldoPendiente());
        entity.setTasaInteres(request.tasaInteres());
        entity.setPlazoMeses(request.plazoMeses());
        entity.setEstado(request.estado());
        entity.setFechaAlta(request.fechaAlta() == null ? LocalDate.now() : request.fechaAlta());
    }
}
