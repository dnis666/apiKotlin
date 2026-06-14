package com.portfolio.customerproductapi

import org.hamcrest.Matchers.containsString
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.post
import org.springframework.test.web.servlet.get

@SpringBootTest
@AutoConfigureMockMvc
class CustomerControllerIntegrationTest @Autowired constructor(
    private val mockMvc: MockMvc,
) {

    @Test
    fun `should create customer`() {
        val payload = """
            {
              "name": "Ana Souza",
              "email": "ana@email.com",
              "phone": "31977777777"
            }
        """.trimIndent()

        mockMvc.post("/api/customers") {
            contentType = MediaType.APPLICATION_JSON
            content = payload
        }
            .andExpect {
                status { isCreated() }
                jsonPath("$.id") { isNumber() }
                jsonPath("$.name") { value("Ana Souza") }
                jsonPath("$.email") { value("ana@email.com") }
                jsonPath("$.phone") { value("31977777777") }
            }
    }

    @Test
    fun `should list customers`() {
        mockMvc.get("/api/customers")
            .andExpect {
                status { isOk() }
                jsonPath("$") { isArray() }
            }
    }

    @Test
    fun `should return validation error when customer payload is invalid`() {
        val payload = """
            {
              "name": "",
              "email": "invalid-email",
              "phone": ""
            }
        """.trimIndent()

        mockMvc.post("/api/customers") {
            contentType = MediaType.APPLICATION_JSON
            content = payload
        }
            .andExpect {
                status { isBadRequest() }
                jsonPath("$.status") { value(400) }
                jsonPath("$.error") { value("Validation Error") }
                jsonPath("$.message") { value(containsString("Name must not be blank")) }
            }
    }
}
