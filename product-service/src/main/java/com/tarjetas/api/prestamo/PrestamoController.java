package com.tarjetas.api.prestamo;

import com.tarjetas.api.prestamo.dto.PrestamoRequest;
import com.tarjetas.api.prestamo.dto.PrestamoResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    @Autowired
    private PrestamoService prestamoService;

    @PostMapping("/agregar")
    public PrestamoResponse addPrestamo(@RequestBody PrestamoRequest prestamo) {
        return prestamoService.addPrestamo(prestamo);
    }

    @GetMapping
    public List<PrestamoResponse> getPrestamos() {
        return prestamoService.getPrestamos();
    }

    @GetMapping("/{id}")
    public Optional<PrestamoResponse> getPrestamoById(@PathVariable Long id) {
        return prestamoService.getPrestamoById(id);
    }

    @GetMapping("/cliente/{clienteId}")
    public List<PrestamoResponse> getPrestamosByCliente(@PathVariable Long clienteId) {
        return prestamoService.getPrestamosByCliente(clienteId);
    }

    @DeleteMapping("/eliminar/{id}")
    public void deletePrestamo(@PathVariable Long id) {
        prestamoService.deleteById(id);
    }
}
