package com.shoppingcart.redcart.repositories;

import com.shoppingcart.redcart.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
}