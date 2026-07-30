package com.tarjetas.api.tarjeta;

import com.tarjetas.api.dolar.Dolar;
import com.tarjetas.api.dolar.DolarClient;
import com.tarjetas.api.tarjeta.dto.TarjetaRequest;
import com.tarjetas.api.tarjeta.dto.TarjetaResponse;
import com.tarjetas.api.tarjeta.mapper.TarjetaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarjetaService {

    @Autowired
    private TarjetaRepository tarjetaRepository;

    @Autowired
    private DolarClient dolarClient;

    @Autowired
    private TarjetaMapper tarjetaMapper;

    public List<TarjetaResponse> getTarjetas() {
        return tarjetaRepository.findAll().stream()
                .map(tarjetaMapper::toResponse)
                .toList();
    }

    public Optional<TarjetaResponse> getTarjetaById(Long id) {
        return tarjetaRepository.findById(id)
                .map(tarjetaMapper::toResponse);
    }

    public List<TarjetaResponse> getTarjetasByCliente(Long clienteId) {
        return tarjetaRepository.findByClienteId(clienteId).stream()
                .map(tarjetaMapper::toResponse)
                .toList();
    }

    public List<TarjetaResponse> getTarjetasByEstado(EstadoTarjeta estado) {
        return tarjetaRepository.findByEstado(estado).stream()
                .map(tarjetaMapper::toResponse)
                .toList();
    }

    public TarjetaResponse addTarjeta(TarjetaRequest request) {
        Tarjeta tarjeta = tarjetaMapper.toEntity(request);
        return tarjetaMapper.toResponse(tarjetaRepository.save(tarjeta));
    }

    public TarjetaResponse updateEstado(Long id, EstadoTarjeta nuevoEstado) {
        Tarjeta tarjeta = tarjetaRepository.findById(id)
                .orElseThrow(() -> new TarjetaNotFoundException("Tarjeta no encontrada con id: " + id));
        tarjeta.setEstado(nuevoEstado);
        return tarjetaMapper.toResponse(tarjetaRepository.save(tarjeta));
    }

    public void deleteById(Long id) {
        tarjetaRepository.deleteById(id);
    }

    public Dolar getCotizacion() {
        return dolarClient.getDolarOficial();
    }
}
