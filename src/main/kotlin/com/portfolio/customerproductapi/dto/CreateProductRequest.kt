package com.portfolio.customerproductapi.dto

import com.portfolio.customerproductapi.validation.ValidationMessages
import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import java.math.BigDecimal

data class CreateProductRequest(
    @field:NotBlank(message = ValidationMessages.NAME_REQUIRED)
    @field:Size(min = 3, message = ValidationMessages.NAME_MIN_SIZE)
    val name: String?,

    val description: String?,

    @field:NotNull(message = ValidationMessages.PRICE_REQUIRED)
    @field:DecimalMin(value = "0.0", inclusive = false, message = ValidationMessages.PRICE_POSITIVE)
    val price: BigDecimal?,

    @field:NotNull(message = ValidationMessages.STOCK_REQUIRED)
    @field:Min(value = 0, message = ValidationMessages.STOCK_NOT_NEGATIVE)
    val stock: Int?,
)

