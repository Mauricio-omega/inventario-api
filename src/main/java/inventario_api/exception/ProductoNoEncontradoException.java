package inventario_api.exception;

public class ProductoNoEncontradoException extends RuntimeException {
    public ProductoNoEncontradoException(String sku) {
        super("Producto no encontrado con SKU: " + sku);
    }
}