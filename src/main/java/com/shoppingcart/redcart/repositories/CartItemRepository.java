package com.shoppingcart.redcart.repositories;

import com.shoppingcart.redcart.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}