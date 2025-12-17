package io.datachemistry.inventoryservice.model;

import com.fasterxml.uuid.Generators;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author entropywhisperer Entity class representing an inventory item in the service.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "inventories")
public class InventoryEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private UUID inventoryId = Generators.timeBasedEpochGenerator().generate();
  ;
  private String skuCode;
  private Integer quantity;

  public InventoryEntity(String skuCode, Integer quantity) {
    this.skuCode = skuCode;
    this.quantity = quantity;
  }
}
