package com.shoppingcart.redcart.services.cart;

import com.shoppingcart.redcart.exceptions.resource.AlreadyExistsException;
import com.shoppingcart.redcart.exceptions.resource.ResourceNotFoundException;
import com.shoppingcart.redcart.model.Cart;
import com.shoppingcart.redcart.model.CartItem;
import com.shoppingcart.redcart.model.Product;
import com.shoppingcart.redcart.repositories.CartItemRepository;
import com.shoppingcart.redcart.repositories.CartRepository;
import com.shoppingcart.redcart.repositories.CategoryRepository;
import com.shoppingcart.redcart.repositories.ProductRepository;
import com.shoppingcart.redcart.services.product.ProductService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartItemService implements ICartItemService{
    private final CategoryRepository categoryRepository;
    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    @Transactional
    @Override
    public CartItem addItemToCart(Long cartId, Long productId, Long quantity) {

        // 1. get the cart
        // 2. get the product
        // 3. check if the cartitem already exists into the cart, if yes update its quantity
        // 4. fill the details of cartitem
        // 5. add item to cart items list

        Cart cart = cartRepository.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("Cart not found with id: "+cartId));

        for (CartItem item : cart.getCartItems()) {
            if (Objects.equals(item.getProduct().getId(), productId)) {
                item.setQuantity(item.getQuantity() + quantity);
                return item;
            }
        }

        Product product = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product not found with id: "+productId));


        CartItem cartItem = new CartItem();
        cartItem.setProduct(product);
        cartItem.setUnitPrice(product.getPrice());
        cartItem.setQuantity(quantity);
        cartItem.setTotalPrice();

        cart.addItem(cartItem);

        return cartItemRepository.save(cartItem);
    }

    @Transactional
    @Override
    public void removeItemFromCart(Long cartId, Long productId) {
        // 1. if exists item into the cart's cartitems then delete it (cascade will do further work)
        // 2. if not throw exception, that cartitem does not exist

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found with id: "+cartId));

        CartItem cartItem = cart.getCartItems().stream()
                .filter(item -> Objects.equals(item.getProduct().getId(), productId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found! -- CartItemService"));

        cart.removeItem(cartItem);
        cartRepository.save(cart);
    }

    @Transactional
    @Override
    public CartItem updateItemFromCart(Long cartId, Long productId, Long quantity) {
        // 1. check if the cart exists
        // 2. check if the item exists
        // 3. if exists, then add the quantity to existing one

        Cart cart = cartRepository.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("Cart not found! "+cartId));

        CartItem cartItem = cart.getCartItems().stream()
                .filter((item) -> Objects.equals(item.getProduct().getId(), productId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found!"));

        cartItem.setQuantity(quantity);
        cartItem.setTotalPrice();

        cart.updateTotalAmount();

        cartItemRepository.save(cartItem);
        cartRepository.save(cart);

        return cartItem;
    }

    @Override
    public CartItem getCartItem(Long cartId, Long productId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("Cart not found!"));

        return cart.getCartItems().stream()
                .filter(item -> Objects.equals(item.getProduct().getId(), productId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found with product id: "+productId));
    }
}
