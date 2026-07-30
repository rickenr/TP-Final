package com.tarjetas.api.prestamo;

import com.tarjetas.api.prestamo.dto.PrestamoRequest;
import com.tarjetas.api.prestamo.dto.PrestamoResponse;
import com.tarjetas.api.prestamo.mapper.PrestamoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepository;

    @Autowired
    private PrestamoMapper prestamoMapper;

    public List<PrestamoResponse> getPrestamos() {
        return prestamoRepository.findAll().stream()
                .map(prestamoMapper::toResponse)
                .toList();
    }

    public Optional<PrestamoResponse> getPrestamoById(Long id) {
        return prestamoRepository.findById(id)
                .map(prestamoMapper::toResponse);
    }

    public List<PrestamoResponse> getPrestamosByCliente(Long clienteId) {
        return prestamoRepository.findByClienteId(clienteId).stream()
                .map(prestamoMapper::toResponse)
                .toList();
    }

    public PrestamoResponse addPrestamo(PrestamoRequest request) {
        Prestamo prestamo = prestamoMapper.toEntity(request);
        return prestamoMapper.toResponse(prestamoRepository.save(prestamo));
    }

    public void deleteById(Long id) {
        prestamoRepository.deleteById(id);
    }
}
