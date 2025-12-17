package io.datachemistry.inventoryservice.dto.response;

/**
 * @author entropywhisperer Record representing the response for an inventory.
 */
public record InventoryResponse(String sku, int availableQuantity, int requestedQuantity) {}
