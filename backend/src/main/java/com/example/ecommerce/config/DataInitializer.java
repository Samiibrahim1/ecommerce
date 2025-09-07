package com.example.ecommerce.config;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.model.Role;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Configuration
public class DataInitializer {
  @Bean
  CommandLineRunner init(UserRepository users, ProductRepository products, PasswordEncoder encoder) {
    return args -> {
    if (!users.findByUsername("admin").isPresent()) {
        users.save(User.builder()
                .username("admin")
                .password(encoder.encode("admin"))
                .role(Role.ADMIN)
                .build());
    }

    if (products.count() == 0) {
        products.saveAll(Arrays.asList(
            Product.builder().name("USB-C Cable").price(new BigDecimal("5.99")).stock(10).build(),
            Product.builder().name("Wireless Mouse").price(new BigDecimal("14.99")).stock(8).build(),
            Product.builder().name("Mechanical Keyboard").price(new BigDecimal("49.99")).stock(2).build(),
            Product.builder().name("Laptop Stand").price(new BigDecimal("24.50")).stock(0).build()
        ));
    }
};
  }
}
