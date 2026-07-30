package com.tarjetas.api.inversion.mapper;

import com.tarjetas.api.inversion.Inversion;
import com.tarjetas.api.inversion.dto.InversionRequest;
import com.tarjetas.api.inversion.dto.InversionResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class InversionMapper {

    public InversionResponse toResponse(Inversion entity) {
        if (entity == null) return null;
        return new InversionResponse(
            entity.getId(),
            entity.getClienteId(),
            entity.getMontoInvertido(),
            entity.getTipoInversion(),
            entity.getRendimiento(),
            entity.getEstado(),
            entity.getFechaInicio(),
            entity.getFechaVencimiento()
        );
    }

    public Inversion toEntity(InversionRequest request) {
        if (request == null) return null;
        Inversion entity = new Inversion();
        updateEntity(entity, request);
        return entity;
    }

    public void updateEntity(Inversion entity, InversionRequest request) {
        if (entity == null || request == null) return;
        entity.setClienteId(request.clienteId());
        entity.setMontoInvertido(request.montoInvertido());
        entity.setTipoInversion(request.tipoInversion());
        entity.setRendimiento(request.rendimiento());
        entity.setEstado(request.estado());
        entity.setFechaInicio(request.fechaInicio() == null ? LocalDate.now() : request.fechaInicio());
        entity.setFechaVencimiento(request.fechaVencimiento() == null ? LocalDate.now().plusMonths(1) : request.fechaVencimiento());
    }
}
