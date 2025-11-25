package com.shoppingcart.redcart.services.cart;

import com.shoppingcart.redcart.model.CartItem;

public interface ICartItemService {
    CartItem addItemToCart(Long cartId, Long productId, Long quantity);
    void removeItemFromCart(Long cartId, Long productId);
    CartItem updateItemFromCart(Long cartId, Long productId, Long quantity);
    CartItem getCartItem(Long cartId, Long productId);
}
