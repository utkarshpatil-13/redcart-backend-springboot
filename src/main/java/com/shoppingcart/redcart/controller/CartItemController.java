package com.shoppingcart.redcart.controller;

import com.shoppingcart.redcart.model.CartItem;
import com.shoppingcart.redcart.services.cart.CartItemService;
import com.shoppingcart.redcart.services.cart.CartService;
import com.shoppingcart.redcart.utils.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cartItem")
@RequiredArgsConstructor
public class CartItemController {
    private final CartItemService cartItemService;
    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addItemToCart(@RequestParam(required = false) Long cartId, @RequestParam Long productId, @RequestParam Long quantity){

        if(cartId == null){
            cartId = cartService.initializeNewCart();
        }

        CartItem cartItem = cartItemService.addItemToCart(cartId, productId, quantity);
        return ResponseEntity.ok(new ApiResponse("Item added!", cartItem));
    }

    @DeleteMapping("/remove")
    public ResponseEntity<ApiResponse> removeItemFromCart(@RequestParam Long cartId, @RequestParam Long productId){
        cartItemService.removeItemFromCart(cartId, productId);
        return ResponseEntity.ok(new ApiResponse("Item removed!", null));
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateItemFromCart(@RequestParam Long cartId, @RequestParam Long productId, @RequestParam Long quantity){
        CartItem cartItem = cartItemService.updateItemFromCart(cartId, productId, quantity);
        return ResponseEntity.ok(new ApiResponse("Item updated!", cartItem));
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse> getCartItem(@RequestParam Long cartId, @RequestParam Long productId){
        CartItem cartItem = cartItemService.getCartItem(cartId, productId);
        return ResponseEntity.ok(new ApiResponse("Success!", cartItem));
    }
}
