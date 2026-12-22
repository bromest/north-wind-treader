package com.northwindTraderSpringboot.controller;

import com.northwindTraderSpringboot.model.Product;
import com.northwindTraderSpringboot.services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/products")
public class ProductController {
    private ProductService productService;

    public void setProductService(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping
    public List<Product> findAll() {
        return productService.getAllProducts();
    }
    @GetMapping("/id")
    public ResponseEntity<Product> findAllByProductId(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        return  ResponseEntity.ok(product);
    }

}
