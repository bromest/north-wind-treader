package com.northwindTraderSpringboot.services;


import com.northwindTraderSpringboot.model.Product;
import com.northwindTraderSpringboot.repository.ProductRespository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private ProductRespository productRespository;

    public ProductService(ProductRespository productRespository) {
        this.productRespository = productRespository;
    }
    public List<Product> getAllProducts() {
        return productRespository.findAll();
    }
}
