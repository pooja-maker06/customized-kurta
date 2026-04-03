package com.example.kurta.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.kurta.model.KurtaOrder;
import com.example.kurta.repository.KurtaOrderRepository;

@Service
public class KurtaOrderService {

    @Autowired
    private KurtaOrderRepository repository;

    public KurtaOrder saveOrder(KurtaOrder order) {
        return repository.save(order);
    }

    public List<KurtaOrder> getAllOrders() {
        return repository.findAll();
    }
}