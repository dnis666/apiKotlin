package com.portfolio.customerproductapi.validation

object ValidationMessages {
    const val NAME_REQUIRED = "Name must not be blank"
    const val NAME_MIN_SIZE = "Name must have at least 3 characters"
    const val EMAIL_REQUIRED = "Email must not be blank"
    const val EMAIL_INVALID = "Email must be valid"
    const val PHONE_REQUIRED = "Phone must not be blank"
    const val PRICE_REQUIRED = "Price must not be null"
    const val PRICE_POSITIVE = "Price must be greater than zero"
    const val STOCK_REQUIRED = "Stock must not be null"
    const val STOCK_NOT_NEGATIVE = "Stock must not be negative"
}

