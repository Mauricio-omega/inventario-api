package inventario_api.dto;

import jakarta.validation.constraints.Min;

public record DescuentoStockRequest(
        @Min(value = 1, message = "La cantidad a descontar debe ser al menos 1")
        int cantidad
) {}