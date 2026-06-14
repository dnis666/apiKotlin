package com.portfolio.customerproductapi.repository

import com.portfolio.customerproductapi.entity.Product
import org.springframework.data.jpa.repository.JpaRepository

interface ProductRepository : JpaRepository<Product, Long>

