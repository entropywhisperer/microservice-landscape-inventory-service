package io.datachemistry.inventoryservice.exception;

/**
 * @author entropywhisperer Exception thrown when there is an error loading the OpenAPI
 *     specification.
 */
public class OpenApiLoadingException extends RuntimeException {
  public OpenApiLoadingException(String message, Throwable cause) {
    super(message, cause);
  }
}
