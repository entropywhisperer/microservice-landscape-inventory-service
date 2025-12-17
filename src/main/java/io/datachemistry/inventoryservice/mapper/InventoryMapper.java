package io.datachemistry.inventoryservice.mapper;

import io.datachemistry.inventoryservice.dto.response.InventoryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

/**
 * @author entropywhisperer Mapper for converting between {@link
 *     io.datachemistry.inventoryservice.model.InventoryEntity} and Inventory DTOs.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface InventoryMapper {
  InventoryResponse toDto(String sku, int availableQuantity, int requestedQuantity);
}
