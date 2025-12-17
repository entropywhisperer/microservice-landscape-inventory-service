package io.datachemistry.inventoryservice.service;

import io.datachemistry.inventoryservice.dto.response.InventoryResponse;
import io.datachemistry.inventoryservice.exception.ResourceNotFoundException;
import io.datachemistry.inventoryservice.mapper.InventoryMapper;
import io.datachemistry.inventoryservice.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author entropywhisperer
 */
@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {
  private final InventoryRepository inventoryRepository;
  private final InventoryMapper inventoryMapper;

  @Override
  public InventoryResponse getAvailability(String skuCode, Integer quantity) {
    var inventory =
        inventoryRepository
            .findBySkuCode(skuCode)
            .orElseThrow(() -> new ResourceNotFoundException("inventory SKU", skuCode));

    return inventoryMapper.toDto(inventory.getSkuCode(), inventory.getQuantity(), quantity);
  }
}
