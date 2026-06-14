package com.portfolio.customerproductapi.mapper

import com.portfolio.customerproductapi.dto.CreateProductRequest
import com.portfolio.customerproductapi.dto.ProductResponse
import com.portfolio.customerproductapi.entity.Product
import java.math.RoundingMode

fun CreateProductRequest.toEntity(): Product =
    Product(
        name = requireNotNull(name).trim(),
        description = description?.trim().orEmpty(),
        price = requireNotNull(price).setScale(2, RoundingMode.HALF_UP),
        stock = requireNotNull(stock),
    )

fun Product.toResponse(): ProductResponse =
    ProductResponse(
        id = requireNotNull(id),
        name = name,
        description = description,
        price = price,
        stock = stock,
    )

