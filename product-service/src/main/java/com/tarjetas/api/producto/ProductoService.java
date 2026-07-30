package com.tarjetas.api.producto;

import com.tarjetas.api.producto.dto.ProductoRequest;
import com.tarjetas.api.producto.dto.ProductoResponse;
import com.tarjetas.api.producto.mapper.ProductoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ProductoMapper productoMapper;

    public List<ProductoResponse> getProductos() {
        return productoRepository.findAll().stream()
                .map(productoMapper::toResponse)
                .toList();
    }

    public Optional<ProductoResponse> getProductoById(Long id) {
        return productoRepository.findById(id)
                .map(productoMapper::toResponse);
    }

    public List<ProductoResponse> getProductosByCliente(Long clienteId) {
        return productoRepository.findByClienteId(clienteId).stream()
                .map(productoMapper::toResponse)
                .toList();
    }

    public List<ProductoResponse> getProductosByTipo(TipoProducto tipo) {
        return productoRepository.findByTipo(tipo).stream()
                .map(productoMapper::toResponse)
                .toList();
    }

    public List<ProductoResponse> getProductosActivos() {
        return productoRepository.findByActivo(true).stream()
                .map(productoMapper::toResponse)
                .toList();
    }

    public ProductoResponse addProducto(ProductoRequest request) {
        Producto producto = productoMapper.toEntity(request);
        return productoMapper.toResponse(productoRepository.save(producto));
    }

    public ProductoResponse updateProducto(Long id, ProductoRequest request) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException("Producto no encontrado con id: " + id));
        productoMapper.updateEntity(producto, request);
        return productoMapper.toResponse(productoRepository.save(producto));
    }

    public void deleteById(Long id) {
        productoRepository.deleteById(id);
    }
}
