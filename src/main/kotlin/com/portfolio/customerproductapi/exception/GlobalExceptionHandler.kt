package com.portfolio.customerproductapi.exception

import jakarta.validation.ConstraintViolationException
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(exception: MethodArgumentNotValidException): ResponseEntity<ApiErrorResponse> {
        val message = exception.bindingResult.fieldErrors
            .mapNotNull { it.defaultMessage }
            .distinct()
            .joinToString("; ")
            .ifBlank { "Invalid request data" }

        return buildResponse(
            status = HttpStatus.BAD_REQUEST,
            error = "Validation Error",
            message = message,
        )
    }

    @ExceptionHandler(ConstraintViolationException::class)
    fun handleConstraintViolation(exception: ConstraintViolationException): ResponseEntity<ApiErrorResponse> {
        val message = exception.constraintViolations
            .map { it.message }
            .distinct()
            .joinToString("; ")
            .ifBlank { "Invalid request data" }

        return buildResponse(
            status = HttpStatus.BAD_REQUEST,
            error = "Validation Error",
            message = message,
        )
    }

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleUnreadableMessage(exception: HttpMessageNotReadableException): ResponseEntity<ApiErrorResponse> =
        buildResponse(
            status = HttpStatus.BAD_REQUEST,
            error = "Bad Request",
            message = "Malformed JSON request",
        )

    @ExceptionHandler(DataIntegrityViolationException::class)
    fun handleDataIntegrity(exception: DataIntegrityViolationException): ResponseEntity<ApiErrorResponse> =
        buildResponse(
            status = HttpStatus.CONFLICT,
            error = "Data Integrity Violation",
            message = "Request conflicts with persisted data",
        )

    @ExceptionHandler(Exception::class)
    fun handleGeneric(exception: Exception): ResponseEntity<ApiErrorResponse> =
        buildResponse(
            status = HttpStatus.INTERNAL_SERVER_ERROR,
            error = "Internal Server Error",
            message = "Unexpected error while processing the request",
        )

    private fun buildResponse(
        status: HttpStatus,
        error: String,
        message: String,
    ): ResponseEntity<ApiErrorResponse> =
        ResponseEntity
            .status(status)
            .body(
                ApiErrorResponse(
                    status = status.value(),
                    error = error,
                    message = message,
                ),
            )
}

