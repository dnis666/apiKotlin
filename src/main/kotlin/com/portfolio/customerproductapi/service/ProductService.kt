package com.portfolio.customerproductapi.service

import com.portfolio.customerproductapi.dto.CreateProductRequest
import com.portfolio.customerproductapi.dto.ProductResponse
import com.portfolio.customerproductapi.mapper.toEntity
import com.portfolio.customerproductapi.mapper.toResponse
import com.portfolio.customerproductapi.repository.ProductRepository
import org.springframework.data.domain.Sort
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ProductService(
    private val productRepository: ProductRepository,
) {

    @Transactional
    fun create(request: CreateProductRequest): ProductResponse =
        productRepository
            .save(request.toEntity())
            .toResponse()

    @Transactional(readOnly = true)
    fun findAll(): List<ProductResponse> =
        productRepository
            .findAll(Sort.by(Sort.Direction.ASC, "id"))
            .map { it.toResponse() }
}

