package com.northwindTraderSpringboot.repository;

import com.northwindTraderSpringboot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.math.BigDecimal;

@Repository
public interface ProductRespository extends JpaRepository<Product, Long>  {
    List<Product> findByCategoryId(String category);
    List<Product> findByUnitPriceBetween(BigDecimal min, BigDecimal max);
    List<Product> findByProductName(String name);
}
