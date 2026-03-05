package com.example.Coffee.Controller;

import com.example.Coffee.Entity.*;
import com.example.Coffee.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/orders")

public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/user/{userId}")
    public List<Order> getUserOrders(@PathVariable Long userId) {

        User user = userRepository.findById(userId).orElseThrow();
        return orderRepository.findByUser(user);
    }
}