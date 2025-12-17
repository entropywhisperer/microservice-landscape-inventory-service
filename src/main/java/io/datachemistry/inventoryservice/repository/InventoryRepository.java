package io.datachemistry.inventoryservice.repository;

import io.datachemistry.inventoryservice.model.InventoryEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author entropywhisperer Repository interface for managing {@link
 *     io.datachemistry.inventoryservice.model.InventoryEntity} instances.
 */
@Repository
public interface InventoryRepository extends JpaRepository<InventoryEntity, Long> {
  Optional<InventoryEntity> findBySkuCode(String skuCode);
}
