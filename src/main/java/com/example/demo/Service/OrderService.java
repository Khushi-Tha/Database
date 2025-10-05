package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Order;

import com.example.demo.Repository.OrderRepository;

@Service
public class OrderService {
	
	@Autowired
	private OrderRepository orderRepository;

    public Order saveOrder(Long orderId, Order newOrder) {
        // if you want to link existing orderId, you can modify this logic
        newOrder.setId(orderId);
        return orderRepository.save(newOrder);
    }
}
