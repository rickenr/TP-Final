package com.tarjetas.api.tarjeta;

import com.tarjetas.api.dolar.Dolar;
import com.tarjetas.api.tarjeta.dto.TarjetaRequest;
import com.tarjetas.api.tarjeta.dto.TarjetaResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarjetas")
public class TarjetaController {

    @Autowired
    private TarjetaService tarjetaService;

    @PostMapping("/agregar")
    public TarjetaResponse addTarjeta(@RequestBody TarjetaRequest tarjeta) {
        return tarjetaService.addTarjeta(tarjeta);
    }

    @GetMapping
    public List<TarjetaResponse> getTarjetas() {
        return tarjetaService.getTarjetas();
    }

    @GetMapping("/{id}")
    public Optional<TarjetaResponse> getTarjetaById(@PathVariable Long id) {
        return tarjetaService.getTarjetaById(id);
    }

    @GetMapping("/cliente/{clienteId}")
    public List<TarjetaResponse> getTarjetasByCliente(@PathVariable Long clienteId) {
        return tarjetaService.getTarjetasByCliente(clienteId);
    }

    @GetMapping("/estado/{estado}")
    public List<TarjetaResponse> getTarjetasByEstado(@PathVariable EstadoTarjeta estado) {
        return tarjetaService.getTarjetasByEstado(estado);
    }

    @PatchMapping("/{id}/estado/{nuevoEstado}")
    public TarjetaResponse updateEstado(@PathVariable Long id, @PathVariable EstadoTarjeta nuevoEstado) {
        return tarjetaService.updateEstado(id, nuevoEstado);
    }

    @DeleteMapping("/eliminar/{id}")
    public void deleteTarjeta(@PathVariable Long id) {
        tarjetaService.deleteById(id);
    }

    @GetMapping("/cotizacion/mep")
    public Dolar getCotizacion() {
        return tarjetaService.getCotizacion();
    }
}
