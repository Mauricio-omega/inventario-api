package inventario_api.service;

import inventario_api.dto.ProductoRequest;
import inventario_api.dto.ProductoResponse;
import inventario_api.entity.ProductoEntity;
import inventario_api.exception.ProductoNoEncontradoException;
import inventario_api.exception.StockInsuficienteException;
import inventario_api.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventarioServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private InventarioService inventarioService;

    @Test
    void descontarStock_conStockSuficiente_actualizaYDevuelveNuevoStock() {
        // 1. Arrange (Preparar el escenario)
        ProductoEntity productoSimulado = new ProductoEntity("SKU-01", "Teclado", new BigDecimal("45000.00"), 10);
        when(productoRepository.findBySku("SKU-01")).thenReturn(Optional.of(productoSimulado));

        // 2. Act (Ejecutar el método a probar)
        ProductoResponse resultado = inventarioService.descontarStock("SKU-01", 3);

        // 3. Assert (Verificar resultados)
        assertEquals(7, resultado.stock());
        assertEquals("SKU-01", resultado.sku());
        verify(productoRepository, times(1)).findBySku("SKU-01");
    }

    @Test
    void descontarStock_conStockInsuficiente_lanzaExcepcion() {
        // Arrange
        ProductoEntity productoSimulado = new ProductoEntity("SKU-01", "Teclado", new BigDecimal("45000.00"), 2);
        when(productoRepository.findBySku("SKU-01")).thenReturn(Optional.of(productoSimulado));

        // Act & Assert
        assertThrows(StockInsuficienteException.class, () -> {
            inventarioService.descontarStock("SKU-01", 5);
        });
    }

    @Test
    void buscarPorSku_cuandoNoExiste_lanzaProductoNoEncontradoException() {
        // Arrange
        when(productoRepository.findBySku("INEXISTENTE")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ProductoNoEncontradoException.class, () -> {
            inventarioService.buscarPorSku("INEXISTENTE");
        });
    }

    @Test
    void registrarProducto_cuandoSkuYaExiste_lanzaIllegalArgumentException() {
        // Arrange
        ProductoRequest request = new ProductoRequest("SKU-01", "Mouse", new BigDecimal("15000.00"), 20);
        when(productoRepository.existsBySku("SKU-01")).thenReturn(true);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            inventarioService.registrarProducto(request);
        });
        verify(productoRepository, never()).save(any());
    }
}