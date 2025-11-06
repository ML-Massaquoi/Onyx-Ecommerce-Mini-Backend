package com.onyx.Onyx.Ecommerce.Mini.Backend.service;

import com.onyx.Onyx.Ecommerce.Mini.Backend.model.Cart;
import com.onyx.Onyx.Ecommerce.Mini.Backend.model.CartItem;

public interface CartService {
    Cart createCart();
    Cart getCart(Long cartId);
    Cart addItemToCart(Long cartId, CartItem cartItem);
    Cart removeItemFromCart(Long cartId, Long itemId);
    void deleteCart(Long cartId);
}