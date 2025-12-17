package io.datachemistry.inventoryservice.exception;

import java.util.Objects;
import lombok.Getter;

/**
 * @author entropywhisperer Exception thrown when a requested resource is not found.
 */
@Getter
public class ResourceNotFoundException extends RuntimeException {
  private final String resourceType;
  private final String resourceId;

  public ResourceNotFoundException(String resourceType, String resourceId) {
    super(
        String.format(
            "%s not found with id: %s",
            Objects.requireNonNull(resourceType, "Resource type cannot be null"),
            Objects.requireNonNull(resourceId, "Resource ID cannot be null")));

    this.resourceType = resourceType;
    this.resourceId = resourceId;
  }
}
