package com.portfolio.customerproductapi.mapper

import com.portfolio.customerproductapi.dto.CreateCustomerRequest
import com.portfolio.customerproductapi.dto.CustomerResponse
import com.portfolio.customerproductapi.entity.Customer

fun CreateCustomerRequest.toEntity(): Customer =
    Customer(
        name = requireNotNull(name).trim(),
        email = requireNotNull(email).trim().lowercase(),
        phone = requireNotNull(phone).trim(),
    )

fun Customer.toResponse(): CustomerResponse =
    CustomerResponse(
        id = requireNotNull(id),
        name = name,
        email = email,
        phone = phone,
    )

