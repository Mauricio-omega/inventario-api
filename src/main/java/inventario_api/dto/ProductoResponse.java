package inventario_api.dto;

import java.math.BigDecimal;

public record ProductoResponse(
        String sku,
        String nombre,
        BigDecimal precio,
        int stock
) {}