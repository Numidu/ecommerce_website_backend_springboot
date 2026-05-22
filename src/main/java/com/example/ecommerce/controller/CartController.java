package com.example.ecommerce.controller;

import com.example.ecommerce.model.Cart;
import com.example.ecommerce.repository.CartRepo;
import com.example.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/cart")
public class CartController {

  private final CartService cartService;

   @PostMapping
    public ResponseEntity<Cart> cartSave(@RequestBody Cart cart ) {
        Cart savedata =cartService.saveCart(cart);
        return ResponseEntity.ok().body(savedata);
    }

    @GetMapping
    public ResponseEntity<List<Cart>> cartGetAll( ) {
         List<Cart> data =cartService.findAll();
        return ResponseEntity.ok(data);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> cartDelete(@PathVariable Long id ) {
       cartService.deleteCart(id);
       return ResponseEntity.ok().body("deleted");
    }
}
