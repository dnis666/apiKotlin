package com.portfolio.customerproductapi.dto

import com.portfolio.customerproductapi.validation.ValidationMessages
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class CreateCustomerRequest(
    @field:NotBlank(message = ValidationMessages.NAME_REQUIRED)
    @field:Size(min = 3, message = ValidationMessages.NAME_MIN_SIZE)
    val name: String?,

    @field:NotBlank(message = ValidationMessages.EMAIL_REQUIRED)
    @field:Email(message = ValidationMessages.EMAIL_INVALID)
    val email: String?,

    @field:NotBlank(message = ValidationMessages.PHONE_REQUIRED)
    val phone: String?,
)

