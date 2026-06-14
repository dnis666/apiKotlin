package com.portfolio.customerproductapi.service

import com.portfolio.customerproductapi.dto.CreateCustomerRequest
import com.portfolio.customerproductapi.dto.CustomerResponse
import com.portfolio.customerproductapi.mapper.toEntity
import com.portfolio.customerproductapi.mapper.toResponse
import com.portfolio.customerproductapi.repository.CustomerRepository
import org.springframework.data.domain.Sort
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class CustomerService(
    private val customerRepository: CustomerRepository,
) {

    @Transactional
    fun create(request: CreateCustomerRequest): CustomerResponse =
        customerRepository
            .save(request.toEntity())
            .toResponse()

    @Transactional(readOnly = true)
    fun findAll(): List<CustomerResponse> =
        customerRepository
            .findAll(Sort.by(Sort.Direction.ASC, "id"))
            .map { it.toResponse() }
}

