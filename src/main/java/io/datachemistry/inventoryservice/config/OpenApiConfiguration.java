package io.datachemistry.inventoryservice.config;

import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.datachemistry.inventoryservice.exception.OpenApiLoadingException;
import io.swagger.v3.core.util.Yaml;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * @author entropywhisperer Configuration class for OpenAPI documentation. Loads additional OpenAPI
 *     definitions from a YAML file. This configuration is only active in the 'dev' profile.
 */
@Configuration
@Profile("dev")
public class OpenApiConfiguration {
  @Value("${openapi.common.title}")
  private String title;

  @Value("${openapi.common.description}")
  private String description;

  @Value("${openapi.common.version}")
  private String version;

  @Value("${openapi.common.contact.name}")
  private String contactName;

  @Value("${openapi.common.contact.email}")
  private String contactEmail;

  @Value("${openapi.common.license}")
  private String license;

  @Bean
  public OpenAPI getOpenApiDocumentation() {
    try (var is = getClass().getClassLoader().getResourceAsStream("openapi/errors.yaml")) {
      if (is == null) {
        throw new IllegalStateException("Could not find openapi/errors.yaml");
      }

      var yaml = new String(is.readAllBytes(), StandardCharsets.UTF_8);

      var external =
          Yaml.mapper().registerModule(new JavaTimeModule()).readValue(yaml, OpenAPI.class);

      return new OpenAPI()
          .components(external.getComponents())
          .info(
              new Info()
                  .title(title)
                  .description(description)
                  .version(version)
                  .contact(new Contact().name(contactName).email(contactEmail))
                  .license(new License().name(license)));
    } catch (IOException exception) {
      throw new OpenApiLoadingException("Failed to load OpenAPI error definitions", exception);
    }
  }
}
