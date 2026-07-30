package com.tarjetas.api.inversion;

import com.tarjetas.api.inversion.dto.InversionRequest;
import com.tarjetas.api.inversion.dto.InversionResponse;
import com.tarjetas.api.inversion.mapper.InversionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InversionService {

    @Autowired
    private InversionRepository inversionRepository;

    @Autowired
    private InversionMapper inversionMapper;

    public List<InversionResponse> getInversiones() {
        return inversionRepository.findAll().stream()
                .map(inversionMapper::toResponse)
                .toList();
    }

    public Optional<InversionResponse> getInversionById(Long id) {
        return inversionRepository.findById(id)
                .map(inversionMapper::toResponse);
    }

    public List<InversionResponse> getInversionesByCliente(Long clienteId) {
        return inversionRepository.findByClienteId(clienteId).stream()
                .map(inversionMapper::toResponse)
                .toList();
    }

    public InversionResponse addInversion(InversionRequest request) {
        Inversion inversion = inversionMapper.toEntity(request);
        return inversionMapper.toResponse(inversionRepository.save(inversion));
    }

    public void deleteById(Long id) {
        inversionRepository.deleteById(id);
    }
}
