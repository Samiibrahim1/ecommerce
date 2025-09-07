package com.example.ecommerce.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderRequest {
  @NotNull private List<Item> items;

  @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
  public static class Item {
    @NotNull private Long productId;
    @NotNull @Min(1) private Integer quantity;
  }
}

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
class OrderItemResponse {
  private Long productId;
  private String name;
  private Integer quantity;
  private BigDecimal priceAtPurchase;
  private BigDecimal subtotal;
}

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
class OrderResponse {
  private Long orderId;
  private List<OrderItemResponse> items;
  private BigDecimal totalAmount;
  private String createdAt;
  private String username;
}
