package inventario_api.model;

import java.math.BigDecimal;

public record Producto(
        String sku,
        String nombre,
        BigDecimal precio,
        int stock
) {}