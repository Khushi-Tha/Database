package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Order;
import com.example.demo.Service.OrderService;

@RestController
@RequestMapping("/ecommerce/order")
public class OrderController {
	
	
	@Autowired
	private OrderService orderService;
	
	@PostMapping("/{orderId}/add")
	
	public ResponseEntity<Order> addOrderId(
	@PathVariable Long orderId,
	@RequestBody  Order newOrder){
		
		Order response = orderService.saveOrder(orderId,newOrder );
		
		return ResponseEntity.created(null).body(response);
	}

}
