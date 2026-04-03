package com.example.kurta.controller;

import com.example.kurta.model.KurtaOrder;
import com.example.kurta.service.KurtaOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class KurtaOrderController {

    @Autowired
    private KurtaOrderService service;

    // TEST API
    @GetMapping("/test")
    public String test() {
        return "Working!";
    }

    // CREATE ORDER
    @PostMapping
    public KurtaOrder createOrder(@RequestBody KurtaOrder order) {
        return service.saveOrder(order);
    }

    // GET ALL
    @GetMapping
    public List<KurtaOrder> getAllOrders() {
        return service.getAllOrders();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public KurtaOrder getOrderById(@PathVariable int id) {
        return service.getOrderById(id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable int id) {
        service.deleteOrder(id);
        return "Order deleted";
    }
}