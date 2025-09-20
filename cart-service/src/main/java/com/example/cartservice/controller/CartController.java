package com.example.cartservice.controller;

import com.example.cartservice.model.CartItem;
import com.example.cartservice.repository.CartRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartRepository repo;
    public CartController(CartRepository repo){ this.repo = repo; }

    @PostMapping("/add")
    public ResponseEntity<CartItem> add(@RequestBody CartItem item){
        CartItem saved = repo.save(item);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getByUser(@PathVariable Long userId){
        return repo.findByUserId(userId);
    }
}
