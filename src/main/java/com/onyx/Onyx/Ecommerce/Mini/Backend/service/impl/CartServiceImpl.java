package com.onyx.Onyx.Ecommerce.Mini.Backend.service.impl;

import com.onyx.Onyx.Ecommerce.Mini.Backend.model.Cart;
import com.onyx.Onyx.Ecommerce.Mini.Backend.model.CartItem;
import com.onyx.Onyx.Ecommerce.Mini.Backend.repository.CartRepository;
import com.onyx.Onyx.Ecommerce.Mini.Backend.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    @Autowired
    public CartServiceImpl(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    public Cart createCart() {
        Cart cart = new Cart();
        return cartRepository.save(cart);
    }

    @Override
    public Cart getCart(Long cartId) {
        return cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
    }

    @Override
    public Cart addItemToCart(Long cartId, CartItem cartItem) {
        Cart cart = getCart(cartId);
        cart.addItem(cartItem);
        return cartRepository.save(cart);
    }

    @Override
    public Cart removeItemFromCart(Long cartId, Long itemId) {
        Cart cart = getCart(cartId);
        cart.removeItem(itemId);
        return cartRepository.save(cart);
    }

    @Override
    public void deleteCart(Long cartId) {
        cartRepository.deleteById(cartId);
    }
}