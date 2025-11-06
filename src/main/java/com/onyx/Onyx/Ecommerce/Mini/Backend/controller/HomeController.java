package com.onyx.Onyx.Ecommerce.Mini.Backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/")
public class HomeController {

    @GetMapping
    public ResponseEntity<Map<String, Object>> index() {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("application", "Onyx Ecommerce Mini Backend");
        body.put("status", "running");
        body.put("endpoints", Map.of(
                "GET /api/products", "list products",
                "GET /api/products/{id}", "get product by id",
                "POST /api/products", "create product",
                "PUT /api/products/{id}", "update product",
                "DELETE /api/products/{id}", "delete product",
                "POST /api/carts", "create cart",
                "GET /api/carts/{cartId}", "get cart",
                "POST /api/carts/{cartId}/items", "add item to cart",
                "DELETE /api/carts/{cartId}/items/{itemId}", "remove item"
        ));
        return ResponseEntity.ok(body);
    }
}
