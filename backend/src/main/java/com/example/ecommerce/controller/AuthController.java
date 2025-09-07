package com.example.ecommerce.controller;

import com.example.ecommerce.dto.AuthRequest;
import com.example.ecommerce.dto.AuthResponse;
import com.example.ecommerce.dto.RegisterRequest;
import com.example.ecommerce.model.Role;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepository;
import com.example.ecommerce.security.JwtService;
import com.example.ecommerce.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/auth")
public class AuthController {

  private final AuthenticationManager authenticationManager;
  private final UserService userService;
  private final JwtService jwtService;
  private final UserRepository userRepository;

  public AuthController(AuthenticationManager authenticationManager, UserService userService, JwtService jwtService,
                        UserRepository userRepository) {
    this.authenticationManager = authenticationManager;
    this.userService = userService;
    this.jwtService = jwtService;
    this.userRepository = userRepository;
  }

  @PostMapping("/register")
  public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
    if (userRepository.findByUsername(req.getUsername()).isPresent())
      return ResponseEntity.badRequest().body("Username already exists");
    User user = userService.register(req.getUsername(), req.getPassword(), Role.USER);
    String token = jwtService.generateToken(user.getUsername(), user.getRole().name());
    return ResponseEntity.ok(new AuthResponse(token, user.getRole().name(), user.getUsername()));
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@Valid @RequestBody AuthRequest req) {
    try {
      authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
    } catch (AuthenticationException ex) {
      return ResponseEntity.status(401).body("Invalid credentials");
    }
    User user = userRepository.findByUsername(req.getUsername()).orElseThrow(null);
    String token = jwtService.generateToken(user.getUsername(), user.getRole().name());
    return ResponseEntity.ok(new AuthResponse(token, user.getRole().name(), user.getUsername()));
  }
}
