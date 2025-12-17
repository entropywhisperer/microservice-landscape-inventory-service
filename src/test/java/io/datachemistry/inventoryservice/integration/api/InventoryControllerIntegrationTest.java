package io.datachemistry.inventoryservice.integration.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import io.datachemistry.inventoryservice.api.InventoryController;
import io.datachemistry.inventoryservice.service.InventoryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

/**
 * @author entropywhisperer
 */
@WebMvcTest(controllers = InventoryController.class)
class InventoryControllerIntegrationTest {
  @Autowired private MockMvc mockMvc;

  @MockitoBean private InventoryService inventoryService;

  @Test
  void getAvailability_EmptySku_Return400() throws Exception {
    mockMvc
        .perform(
            get("/inventories/{sku}", " ").param("quantity", "1").header("API-Version", "1.0.0"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.title").value("Constraint Violation"))
        .andExpect(jsonPath("$.violations[0]").value("Inventory SKU Code must be present"));
  }

  @Test
  void getAvailability_NegativeQuantity_Return400() throws Exception {
    mockMvc
        .perform(
            get("/inventories/{sku}", "IPHONE_XL_ML")
                .param("quantity", "-1")
                .header("API-Version", "1.0.0"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.title").value("Constraint Violation"))
        .andExpect(jsonPath("$.violations[0]").value("Inventory quantity must be positive"));
  }
}
