package com.portfolio.customerproductapi.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Contact
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.servers.Server
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfig {

    @Bean
    fun customerProductOpenApi(): OpenAPI =
        OpenAPI()
            .info(
                Info()
                    .title("Customer Product API")
                    .description("REST API for customer and product management built with Kotlin and Spring Boot 3.")
                    .version("v1")
                    .contact(
                        Contact()
                            .name("Portfolio Project")
                            .url("https://github.com/"),
                    ),
            )
            .servers(
                listOf(
                    Server()
                        .url("http://localhost:8080")
                        .description("Local development server"),
                ),
            )
}

