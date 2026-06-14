package com.portfolio.customerproductapi.repository

import com.portfolio.customerproductapi.entity.Customer
import org.springframework.data.jpa.repository.JpaRepository

interface CustomerRepository : JpaRepository<Customer, Long>

