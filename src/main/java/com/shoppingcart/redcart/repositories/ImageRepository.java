package com.shoppingcart.redcart.repositories;

import com.shoppingcart.redcart.model.Image;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepository extends JpaRepository<Image, Long> {
}