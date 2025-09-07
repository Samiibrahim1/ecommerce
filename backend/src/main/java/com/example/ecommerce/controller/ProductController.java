package com.example.ecommerce.controller;

import com.example.ecommerce.dto.ProductRequest;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping
public class ProductController {
  private final ProductService productService;
  public ProductController(ProductService productService) { this.productService = productService; }

  @GetMapping("/products")
  public List<Product> listProducts() { return productService.listAll(); }

  @PostMapping("/products")
  public ResponseEntity<Product> addProduct(@Valid @RequestBody ProductRequest req) {
    Product created = productService.addProduct(req);
    return ResponseEntity.ok(created);
  }
}
