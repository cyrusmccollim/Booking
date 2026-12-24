package org.example.booking;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.mysql.MySQLContainer;

/** Starts a throwaway MySQL in Docker for tests and points the datasource at it. */
@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {

    @Bean
    @ServiceConnection
    MySQLContainer mysql() {
        return new MySQLContainer("mysql:8.4")
                .withCommand("--transaction-isolation=READ-COMMITTED",
                        "--character-set-server=utf8mb4",
                        "--collation-server=utf8mb4_0900_ai_ci");
    }
}
