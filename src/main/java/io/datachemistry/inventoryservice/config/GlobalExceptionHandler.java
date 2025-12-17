package io.datachemistry.inventoryservice.config;

import io.datachemistry.inventoryservice.exception.ResourceNotFoundException;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.net.URI;
import java.time.Instant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author entropywhisperer Global exception handler for REST controllers.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
  private static final String PROPERTY_TIMESTAMP = "timestamp";
  private static final String PROPERTY_DEFAULT_TYPE = "about:blank";

  @Hidden
  @ExceptionHandler(ResourceNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ProblemDetail handleResourceNotFound(ResourceNotFoundException exception) {
    log.warn(
        "Resource not found: {} with ID: {}",
        exception.getResourceType(),
        exception.getResourceId());

    var problemDetail =
        ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
    problemDetail.setTitle("Resource not found");
    problemDetail.setProperty("resourceType", exception.getResourceType());
    problemDetail.setProperty("resourceId", exception.getResourceId());
    problemDetail.setProperty(PROPERTY_TIMESTAMP, Instant.now());

    // RFC for generic errors
    problemDetail.setType(URI.create(PROPERTY_DEFAULT_TYPE));

    return problemDetail;
  }

  @Hidden
  @ExceptionHandler(ConstraintViolationException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ProblemDetail handleConstraintViolation(ConstraintViolationException exception) {
    log.warn("Constraint violation: {}", exception.getMessage());

    var violations =
        exception.getConstraintViolations().stream().map(ConstraintViolation::getMessage).toList();

    var problemDetail =
        ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Request validation failed");

    problemDetail.setTitle("Constraint Violation");
    problemDetail.setProperty("violations", violations);
    problemDetail.setProperty(PROPERTY_TIMESTAMP, Instant.now());

    // RFC for generic errors
    problemDetail.setType(URI.create(PROPERTY_DEFAULT_TYPE));

    return problemDetail;
  }

  @Hidden
  @ExceptionHandler(MethodArgumentNotValidException.class)
  @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
  public ProblemDetail handleMethodArgumentNotValidException(
      MethodArgumentNotValidException exception) {
    log.warn("Validation failed: {}", exception.getMessage());

    var errors =
        exception.getAllErrors().stream()
            .map(DefaultMessageSourceResolvable::getDefaultMessage)
            .toList();

    var problemDetail =
        ProblemDetail.forStatusAndDetail(
            HttpStatus.UNPROCESSABLE_CONTENT, "Request validation failed");

    problemDetail.setTitle("Validation Error");
    problemDetail.setProperty("errors", errors);
    problemDetail.setProperty(PROPERTY_TIMESTAMP, Instant.now());

    // RFC for generic errors
    problemDetail.setType(URI.create(PROPERTY_DEFAULT_TYPE));

    return problemDetail;
  }

  @Hidden
  @ExceptionHandler(Exception.class)
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public ProblemDetail handleGenericException(Exception exception) {
    log.error("Internal server error: {}", exception.getMessage(), exception);

    var problemDetail =
        ProblemDetail.forStatusAndDetail(
            HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred");

    problemDetail.setTitle("Internal Server Error");
    problemDetail.setProperty(PROPERTY_TIMESTAMP, Instant.now());

    // RFC for generic errors
    problemDetail.setType(URI.create(PROPERTY_DEFAULT_TYPE));

    return problemDetail;
  }
}
