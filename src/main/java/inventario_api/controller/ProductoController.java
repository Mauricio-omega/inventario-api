package inventario_api.controller;

import inventario_api.dto.DescuentoStockRequest;
import inventario_api.dto.ProductoRequest;
import inventario_api.dto.ProductoResponse;
import inventario_api.service.InventarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final InventarioService inventarioService;

    public ProductoController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @PostMapping
    public ResponseEntity<ProductoResponse> crear(@Valid @RequestBody ProductoRequest request) {
        ProductoResponse creado = inventarioService.registrarProducto(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping("/{sku}")
    public ResponseEntity<ProductoResponse> obtenerPorSku(@PathVariable String sku) {
        return ResponseEntity.ok(inventarioService.buscarPorSku(sku));
    }

    @GetMapping("/stock-bajo")
    public ResponseEntity<List<ProductoResponse>> listarStockBajo(
            @RequestParam(defaultValue = "10") int umbral) {
        return ResponseEntity.ok(inventarioService.listarConStockBajo(umbral));
    }

    @PatchMapping("/{sku}/descontar")
    public ResponseEntity<ProductoResponse> descontarStock(
            @PathVariable String sku,
            @Valid @RequestBody DescuentoStockRequest request) {
        return ResponseEntity.ok(inventarioService.descontarStock(sku, request.cantidad()));
    }
}