package com.example.Coffee.Controller;

import com.example.Coffee.DTO.AddCartItemRequest;
import com.example.Coffee.Entity.CartItem;
import com.example.Coffee.Service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {

    @Autowired
    private CartService cartService;

    // Add item to cart
    @PostMapping("/{cartId}/items")
    public CartItem addCartItem(@PathVariable Long cartId, @RequestBody AddCartItemRequest request) {
        return cartService.addCartItem(cartId, request.getProductId(), request.getQuantity());
    }

    // Get all items in cart
    @GetMapping("/{cartId}/items")
    public List<CartItem> getCartItems(@PathVariable Long cartId) {
        return cartService.getCartItems(cartId);
    }

    // Delete single item
    @DeleteMapping("/items/{itemId}")
    public String deleteCartItem(@PathVariable Long itemId) {
        cartService.deleteCartItem(itemId);
        return "Item deleted successfully";
    }

    // Clear all items
    @DeleteMapping("/{cartId}/items")
    public String clearCart(@PathVariable Long cartId) {
        cartService.clearCart(cartId);
        return "Cart cleared successfully";
    }
}