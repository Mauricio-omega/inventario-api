package inventario_api.exception;

public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException(String sku, int stockDisponible, int cantidadSolicitada) {
        super("Stock insuficiente para SKU " + sku + ". Disponible: " + stockDisponible + ", solicitado: " + cantidadSolicitada);
    }

}