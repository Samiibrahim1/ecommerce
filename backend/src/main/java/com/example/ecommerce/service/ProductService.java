package com.example.ecommerce.service;

import com.example.ecommerce.dto.ProductRequest;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ProductService {
  private final ProductRepository productRepository;
  public ProductService(ProductRepository productRepository) { this.productRepository = productRepository; }

  public List<Product> listAll() { return productRepository.findAll(); }

  @Transactional
  public Product addProduct(ProductRequest req) {
    Product p = Product.builder().name(req.getName()).price(req.getPrice()).stock(req.getStock()).build();
    return productRepository.save(p);
  }

  public List<Product> lowStock(int threshold) { return productRepository.findByStockLessThan(threshold); }
}
