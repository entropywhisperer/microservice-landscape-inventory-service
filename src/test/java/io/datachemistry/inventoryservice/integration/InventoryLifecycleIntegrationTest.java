package io.datachemistry.inventoryservice.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import io.datachemistry.inventoryservice.dto.response.InventoryResponse;
import io.datachemistry.inventoryservice.model.InventoryEntity;
import io.datachemistry.inventoryservice.repository.InventoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * @author entropywhisperer
 */
@SpringBootTest
@AutoConfigureMockMvc
@Import(TestContainerConfiguration.class)
class InventoryLifecycleIntegrationTest {
  @Autowired private MockMvc mockMvc;

  @Autowired private InventoryRepository inventoryRepository;

  @Autowired private ObjectMapper objectMapper;

  @Test
  void getAvailability_NonExistentSku_ReturnNotFound() throws Exception {
    mockMvc
        .perform(
            get("/inventories/{sku}", "NON-EXISTENT-SKU")
                .param("quantity", "1")
                .header("API-Version", "1.0.0"))
        .andExpect(status().isNotFound());
  }

  @Test
  @Transactional
  void getAvailability_ExistingSku_InventoryRetrievedSuccessfully() throws Exception {
    var inventory = new InventoryEntity("IPHONE_15_MAX_XL", 50);

    var savedInventory = inventoryRepository.save(inventory);

    var requestedQuantity = 10;

    var result =
        mockMvc
            .perform(
                get("/inventories/{sku}", savedInventory.getSkuCode())
                    .param("quantity", String.valueOf(requestedQuantity))
                    .header("API-Version", "1.0.0"))
            .andExpect(status().isOk())
            .andReturn();

    var retrievedContent =
        objectMapper.readValue(result.getResponse().getContentAsString(), InventoryResponse.class);

    assertEquals(savedInventory.getSkuCode(), retrievedContent.sku());
    assertEquals(savedInventory.getQuantity(), retrievedContent.availableQuantity());
    assertEquals(requestedQuantity, retrievedContent.requestedQuantity());
  }
}
