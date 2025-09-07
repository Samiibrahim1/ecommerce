package com.example.ecommerce.controller;

import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.service.OrderService;
import com.example.ecommerce.service.ProductService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/admin")
public class AdminController {
  private final OrderService orderService;
  private final ProductService productService;
  public AdminController(OrderService orderService, ProductService productService) {
    this.orderService = orderService; this.productService = productService;
  }

  @GetMapping("/orders")
  public List<Order> getOrders() { return orderService.findAll(); }

  @GetMapping("/low-stock")
  public List<Product> lowStock() { return productService.lowStock(5); }
}
