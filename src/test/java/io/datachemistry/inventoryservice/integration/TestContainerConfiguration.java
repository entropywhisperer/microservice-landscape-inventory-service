package io.datachemistry.inventoryservice.integration;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

/**
 * @author entropywhisperer
 */
@TestConfiguration(proxyBeanMethods = false)
class TestContainerConfiguration {

  @Bean
  @ServiceConnection
  public PostgreSQLContainer mySQLContainer() {
    try (var mysqlContainer =
        new PostgreSQLContainer(DockerImageName.parse("postgres:18.1"))
            .withDatabaseName("test_db")
            .withUsername("test")
            .withPassword("test")) {
      return mysqlContainer;
    }
  }
}
