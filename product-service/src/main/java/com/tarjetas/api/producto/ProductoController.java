package com.tarjetas.api.producto;

import com.tarjetas.api.producto.dto.ProductoRequest;
import com.tarjetas.api.producto.dto.ProductoResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @PostMapping("/agregar")
    public ProductoResponse addProducto(@RequestBody ProductoRequest producto) {
        return productoService.addProducto(producto);
    }

    @GetMapping
    public List<ProductoResponse> getProductos() {
        return productoService.getProductos();
    }

    @GetMapping("/{id}")
    public Optional<ProductoResponse> getProductoById(@PathVariable Long id) {
        return productoService.getProductoById(id);
    }

    @GetMapping("/cliente/{clienteId}")
    public List<ProductoResponse> getProductosByCliente(@PathVariable Long clienteId) {
        return productoService.getProductosByCliente(clienteId);
    }

    @GetMapping("/tipo/{tipo}")
    public List<ProductoResponse> getProductosByTipo(@PathVariable TipoProducto tipo) {
        return productoService.getProductosByTipo(tipo);
    }

    @GetMapping("/activos")
    public List<ProductoResponse> getProductosActivos() {
        return productoService.getProductosActivos();
    }

    @PutMapping("/actualizar/{id}")
    public ProductoResponse updateProducto(@PathVariable Long id, @RequestBody ProductoRequest producto) {
        return productoService.updateProducto(id, producto);
    }

    @DeleteMapping("/eliminar/{id}")
    public void deleteProducto(@PathVariable Long id) {
        productoService.deleteById(id);
    }
}
