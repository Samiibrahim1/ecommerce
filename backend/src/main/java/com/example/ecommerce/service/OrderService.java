package com.example.ecommerce.service;

import com.example.ecommerce.dto.OrderRequest;
import com.example.ecommerce.model.*;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

  private final OrderRepository orderRepository;
  private final ProductRepository productRepository;
  private final UserRepository userRepository;

  public OrderService(OrderRepository orderRepository, ProductRepository productRepository, UserRepository userRepository) {
    this.orderRepository = orderRepository;
    this.productRepository = productRepository;
    this.userRepository = userRepository;
  }

  @Transactional
  public Order createOrder(String username, OrderRequest req) {
    User user = userRepository.findByUsername(username).orElseThrow(null);

    List<OrderItem> items = new ArrayList<>();
    BigDecimal total = BigDecimal.ZERO;

    for (OrderRequest.Item itemReq : req.getItems()) {
      Product product = productRepository.findByIdForUpdate(itemReq.getProductId())
        .orElseThrow(() -> new IllegalArgumentException("Product not found: " + itemReq.getProductId()));
      if (product.getStock() < itemReq.getQuantity()) {
        throw new IllegalArgumentException("Insufficient stock for: " + product.getName());
      }
      product.setStock(product.getStock() - itemReq.getQuantity());

      BigDecimal price = product.getPrice();
      BigDecimal subtotal = price.multiply(BigDecimal.valueOf(itemReq.getQuantity()));

      OrderItem item = OrderItem.builder()
        .product(product).quantity(itemReq.getQuantity()).priceAtPurchase(price).build();
      items.add(item);
      total = total.add(subtotal);
    }

    Order order = Order.builder()
      .user(user).totalAmount(total).createdAt(Instant.now()).build();

    order = orderRepository.save(order);
    for (OrderItem it : items) it.setOrderRef(order);
    order.setItems(items);

    return orderRepository.save(order);
  }

  public List<Order> findAll() { return orderRepository.findAll(); }
}
