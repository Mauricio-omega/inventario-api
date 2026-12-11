package inventario_api.repository;

import inventario_api.entity.ProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<ProductoEntity, Long> {

    Optional<ProductoEntity> findBySku(String sku);

    boolean existsBySku(String sku);

    List<ProductoEntity> findByStockLessThanEqual(int umbral);
}