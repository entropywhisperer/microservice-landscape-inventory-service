package io.datachemistry.inventoryservice.service;

import io.datachemistry.inventoryservice.dto.response.InventoryResponse;

/**
 * @author entropywhisperer Service interface for managing inventory.
 */
public interface InventoryService {
  InventoryResponse getAvailability(String skuCode, Integer quantity);
}
