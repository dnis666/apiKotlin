package com.portfolio.customerproductapi.controller

import com.portfolio.customerproductapi.dto.CreateCustomerRequest
import com.portfolio.customerproductapi.dto.CustomerResponse
import com.portfolio.customerproductapi.service.CustomerService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/customers")
@Tag(name = "Customers", description = "Endpoints for customer management")
class CustomerController(
    private val customerService: CustomerService,
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create customer")
    fun create(@Valid @RequestBody request: CreateCustomerRequest): CustomerResponse =
        customerService.create(request)

    @GetMapping
    @Operation(summary = "List customers")
    fun findAll(): List<CustomerResponse> =
        customerService.findAll()
}

