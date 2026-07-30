package com.tarjetas.api.tarjeta.mapper;

import com.tarjetas.api.tarjeta.Tarjeta;
import com.tarjetas.api.tarjeta.dto.TarjetaRequest;
import com.tarjetas.api.tarjeta.dto.TarjetaResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class TarjetaMapper {

    public TarjetaResponse toResponse(Tarjeta entity) {
        if (entity == null) return null;
        return new TarjetaResponse(
            entity.getId(),
            entity.getClienteId(),
            entity.getNumeroTarjeta(),
            entity.getTipo(),
            entity.getEstado(),
            entity.getMarca(),
            entity.getLimiteCredito(),
            entity.getSaldoDisponible(),
            entity.getSaldoUtilizado(),
            entity.getFechaVencimiento(),
            entity.getFechaEmision(),
            entity.getFechaAlta(),
            entity.estaProximaAVencer()
        );
    }

    public Tarjeta toEntity(TarjetaRequest request) {
        if (request == null) return null;
        Tarjeta entity = new Tarjeta();
        updateEntity(entity, request);
        entity.setFechaAlta(LocalDateTime.now());
        return entity;
    }

    public void updateEntity(Tarjeta entity, TarjetaRequest request) {
        if (entity == null || request == null) return;
        entity.setClienteId(request.clienteId());
        entity.setNumeroTarjeta(request.numeroTarjeta());
        entity.setTipo(request.tipo());
        entity.setEstado(request.estado());
        entity.setMarca(request.marca());
        entity.setLimiteCredito(request.limiteCredito());
        entity.setSaldoDisponible(request.saldoDisponible());
        entity.setSaldoUtilizado(request.saldoUtilizado());
        entity.setFechaVencimiento(request.fechaVencimiento());
        entity.setFechaEmision(request.fechaEmision() == null ? LocalDate.now() : request.fechaEmision());
        entity.setFechaModificacion(LocalDateTime.now());
    }
}
