package com.portfolio.customerproductapi.controller

import com.portfolio.customerproductapi.dto.CreateProductRequest
import com.portfolio.customerproductapi.dto.ProductResponse
import com.portfolio.customerproductapi.service.ProductService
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
@RequestMapping("/api/products")
@Tag(name = "Products", description = "Endpoints for product management")
class ProductController(
    private val productService: ProductService,
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create product")
    fun create(@Valid @RequestBody request: CreateProductRequest): ProductResponse =
        productService.create(request)

    @GetMapping
    @Operation(summary = "List products")
    fun findAll(): List<ProductResponse> =
        productService.findAll()
}

