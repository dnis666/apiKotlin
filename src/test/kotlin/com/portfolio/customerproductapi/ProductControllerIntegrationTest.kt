package com.portfolio.customerproductapi

import org.hamcrest.Matchers.containsString
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post

@SpringBootTest
@AutoConfigureMockMvc
class ProductControllerIntegrationTest @Autowired constructor(
    private val mockMvc: MockMvc,
) {

    @Test
    fun `should create product`() {
        val payload = """
            {
              "name": "Teclado Mecanico",
              "description": "Teclado mecanico para produtividade",
              "price": 350.00,
              "stock": 12
            }
        """.trimIndent()

        mockMvc.post("/api/products") {
            contentType = MediaType.APPLICATION_JSON
            content = payload
        }
            .andExpect {
                status { isCreated() }
                jsonPath("$.id") { isNumber() }
                jsonPath("$.name") { value("Teclado Mecanico") }
                jsonPath("$.description") { value("Teclado mecanico para produtividade") }
                jsonPath("$.price") { value(350.0) }
                jsonPath("$.stock") { value(12) }
            }
    }

    @Test
    fun `should list products`() {
        mockMvc.get("/api/products")
            .andExpect {
                status { isOk() }
                jsonPath("$") { isArray() }
            }
    }

    @Test
    fun `should return validation error when product payload is invalid`() {
        val payload = """
            {
              "name": "No",
              "description": "Invalid product",
              "price": 0,
              "stock": -1
            }
        """.trimIndent()

        mockMvc.post("/api/products") {
            contentType = MediaType.APPLICATION_JSON
            content = payload
        }
            .andExpect {
                status { isBadRequest() }
                jsonPath("$.status") { value(400) }
                jsonPath("$.error") { value("Validation Error") }
                jsonPath("$.message") { value(containsString("Price must be greater than zero")) }
            }
    }
}
