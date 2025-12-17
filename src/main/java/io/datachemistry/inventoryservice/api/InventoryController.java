package io.datachemistry.inventoryservice.api;

import io.datachemistry.inventoryservice.dto.response.InventoryResponse;
import io.datachemistry.inventoryservice.service.InventoryService;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author entropywhisperer REST controller for managing inventory.
 */
@RestController
@RequestMapping("/inventories")
@Validated
@RequiredArgsConstructor
public class InventoryController {
  private final InventoryService inventoryService;

  @GetMapping(value = "/{sku}", version = "1.0.0")
  @ApiResponse(responseCode = "404", ref = "ResourceNotFoundResponse")
  @ApiResponse(responseCode = "400", ref = "ConstraintViolationResponse")
  @ApiResponse(
      responseCode = "200",
      description = "Stock found",
      content = @Content(schema = @Schema(implementation = InventoryResponse.class)))
  public InventoryResponse getAvailability(
      @PathVariable("sku") @NotBlank(message = "{inventory.sku-code.not-blank}") String skuCode,
      @RequestParam @Positive(message = "{inventory.quantity.positive}") Integer quantity) {
    return inventoryService.getAvailability(skuCode, quantity);
  }
}
