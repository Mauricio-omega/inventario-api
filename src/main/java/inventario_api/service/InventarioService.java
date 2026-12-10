package inventario_api.service;

import inventario_api.dto.ProductoRequest;
import inventario_api.dto.ProductoResponse;
import inventario_api.exception.ProductoNoEncontradoException;
import inventario_api.exception.StockInsuficienteException;
import inventario_api.model.Producto;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class InventarioService {
    private final Map<String, Producto> catalogo = new HashMap<>();

    public ProductoResponse registrarProducto(ProductoRequest request) {
        if (catalogo.containsKey(request.sku())) {
            throw new IllegalArgumentException("Ya existe un producto registrado con el SKU: " + request.sku());
        }

        Producto nuevoProducto = new Producto(
                request.sku(),
                request.nombre(),
                request.precio(),
                request.stock()
        );

        catalogo.put(nuevoProducto.sku(), nuevoProducto);
        return toResponse(nuevoProducto);
    }

    public ProductoResponse buscarPorSku(String sku) {
        Producto producto = obtenerProductoInterno(sku);
        return toResponse(producto);
    }

    public ProductoResponse descontarStock(String sku, int cantidad) {
        Producto actual = obtenerProductoInterno(sku);

        if (actual.stock() < cantidad) {
            throw new StockInsuficienteException(sku, actual.stock(), cantidad);
        }

        Producto actualizado = new Producto(
                actual.sku(),
                actual.nombre(),
                actual.precio(),
                actual.stock() - cantidad
        );

        catalogo.put(sku, actualizado);
        return toResponse(actualizado);
    }

    public List<ProductoResponse> listarConStockBajo(int umbral) {
        return catalogo.values().stream()
                .filter(p -> p.stock() <= umbral)
                .map(this::toResponse)
                .toList();
    }

    private Producto obtenerProductoInterno(String sku) {
        return Optional.ofNullable(catalogo.get(sku))
                .orElseThrow(() -> new ProductoNoEncontradoException(sku));
    }

    private ProductoResponse toResponse(Producto producto) {
        return new ProductoResponse(
                producto.sku(),
                producto.nombre(),
                producto.precio(),
                producto.stock()
        );
    }
}