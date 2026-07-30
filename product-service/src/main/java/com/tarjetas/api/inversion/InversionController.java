package com.tarjetas.api.inversion;

import com.tarjetas.api.inversion.dto.InversionRequest;
import com.tarjetas.api.inversion.dto.InversionResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/inversiones")
public class InversionController {

    @Autowired
    private InversionService inversionService;

    @PostMapping("/agregar")
    public InversionResponse addInversion(@RequestBody InversionRequest inversion) {
        return inversionService.addInversion(inversion);
    }

    @GetMapping
    public List<InversionResponse> getInversiones() {
        return inversionService.getInversiones();
    }

    @GetMapping("/{id}")
    public Optional<InversionResponse> getInversionById(@PathVariable Long id) {
        return inversionService.getInversionById(id);
    }

    @GetMapping("/cliente/{clienteId}")
    public List<InversionResponse> getInversionesByCliente(@PathVariable Long clienteId) {
        return inversionService.getInversionesByCliente(clienteId);
    }

    @DeleteMapping("/eliminar/{id}")
    public void deleteInversion(@PathVariable Long id) {
        inversionService.deleteById(id);
    }
}
