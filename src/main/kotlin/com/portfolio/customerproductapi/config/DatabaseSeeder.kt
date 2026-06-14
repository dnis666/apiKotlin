package com.portfolio.customerproductapi.config

import com.portfolio.customerproductapi.entity.Customer
import com.portfolio.customerproductapi.entity.Product
import com.portfolio.customerproductapi.repository.CustomerRepository
import com.portfolio.customerproductapi.repository.ProductRepository
import java.math.BigDecimal
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class DatabaseSeeder {

    @Bean
    fun seedDatabase(
        customerRepository: CustomerRepository,
        productRepository: ProductRepository,
    ) = CommandLineRunner {
        if (customerRepository.count() == 0L) {
            customerRepository.saveAll(
                listOf(
                    Customer(
                        name = "João Silva",
                        email = "joao@email.com",
                        phone = "31999999999",
                    ),
                    Customer(
                        name = "Maria Oliveira",
                        email = "maria@email.com",
                        phone = "31988888888",
                    ),
                ),
            )
        }

        if (productRepository.count() == 0L) {
            productRepository.saveAll(
                listOf(
                    Product(
                        name = "Notebook Dell",
                        description = "Notebook para desenvolvimento",
                        price = BigDecimal("4500.00"),
                        stock = 10,
                    ),
                    Product(
                        name = "Monitor LG",
                        description = "Monitor ultrawide para produtividade",
                        price = BigDecimal("1800.00"),
                        stock = 6,
                    ),
                ),
            )
        }
    }
}
