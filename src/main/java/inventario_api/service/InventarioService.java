package inventario_api.service;

import inventario_api.dto.ProductoRequest;
import inventario_api.dto.ProductoResponse;
import inventario_api.entity.ProductoEntity;
import inventario_api.exception.ProductoNoEncontradoException;
import inventario_api.exception.StockInsuficienteException;
import inventario_api.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InventarioService {

    private final ProductoRepository productoRepository;

    public InventarioService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Transactional
    public ProductoResponse registrarProducto(ProductoRequest request) {
        if (productoRepository.existsBySku(request.sku())) {
            throw new IllegalArgumentException("Ya existe un producto registrado con el SKU: " + request.sku());
        }

        ProductoEntity entidad = new ProductoEntity(
                request.sku(),
                request.nombre(),
                request.precio(),
                request.stock()
        );

        ProductoEntity guardado = productoRepository.save(entidad);
        return toResponse(guardado);
    }

    @Transactional(readOnly = true)
    public ProductoResponse buscarPorSku(String sku) {
        ProductoEntity entidad = obtenerEntidadPorSku(sku);
        return toResponse(entidad);
    }

    @Transactional
    public ProductoResponse descontarStock(String sku, int cantidad) {
        ProductoEntity actual = obtenerEntidadPorSku(sku);

        if (actual.getStock() < cantidad) {
            throw new StockInsuficienteException(sku, actual.getStock(), cantidad);
        }

        actual.setStock(actual.getStock() - cantidad);
        return toResponse(actual);
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> listarConStockBajo(int umbral) {
        return productoRepository.findByStockLessThanEqual(umbral).stream()
                .map(this::toResponse)
                .toList();
    }

    private ProductoEntity obtenerEntidadPorSku(String sku) {
        return productoRepository.findBySku(sku)
                .orElseThrow(() -> new ProductoNoEncontradoException(sku));
    }

    private ProductoResponse toResponse(ProductoEntity entidad) {
        return new ProductoResponse(
                entidad.getSku(),
                entidad.getNombre(),
                entidad.getPrecio(),
                entidad.getStock()
        );
    }
}