package com.example.demo.controller;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.CartResponse;
import com.example.demo.entity.Cart;
import com.example.demo.entity.User;
import com.example.demo.service.CartService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping
    public CartResponse getCart(@AuthenticationPrincipal User user) {
        return cartService.getCart(user);
    }

    @PostMapping("/add")
    public Cart addToCart(Authentication authentication,
                          @RequestParam Long productId,
                          @RequestParam int quantity) {

        User user = (User) authentication.getPrincipal();
        return cartService.addToCart(user, productId, quantity);
    }

    @DeleteMapping("/remove")
    public String removeFromCart(Authentication authentication,
                                 @RequestParam Long productId) {

        User user = (User) authentication.getPrincipal();
        cartService.removeFromCart(user, productId);
        return "Item dihapus dari cart";
    }

    @DeleteMapping("/clear")
    public String clearCart(Authentication authentication) {

        User user = (User) authentication.getPrincipal();
        cartService.clearCart(user);
        return "Cart dikosongkan";
    }
}