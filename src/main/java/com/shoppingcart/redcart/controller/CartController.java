package com.shoppingcart.redcart.controller;

import com.shoppingcart.redcart.model.Cart;
import com.shoppingcart.redcart.services.cart.CartService;
import com.shoppingcart.redcart.utils.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @GetMapping("/{cartId}")
    public ResponseEntity<ApiResponse> getCart(@PathVariable Long cartId){
        Cart cart = cartService.getCart(cartId);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Success!", cart));
    }

    @DeleteMapping("/{cartId}")
    public ResponseEntity<ApiResponse> removeCart(@PathVariable Long cartId){
        cartService.clearCart(cartId);
        return ResponseEntity.ok(new ApiResponse("Clear Cart Success!", null));
    }

    @GetMapping("/totalAmount/{cartId}")
    public ResponseEntity<ApiResponse> getCartTotalAmount(@PathVariable Long cartId){
        BigDecimal totalAmount = cartService.getTotalPrice(cartId);
        return ResponseEntity.ok(new ApiResponse("Cart Total Amount", totalAmount));
    }

}
