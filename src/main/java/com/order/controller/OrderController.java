package com.order.controller;

import com.order.client.service.CustomerClientService;
import com.order.client.service.model.CustomerResponse;
import com.order.entity.Orders;
import com.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final CustomerClientService customerClientService;

    // GET all orders
    @GetMapping("/all")
    public ResponseEntity<List<Orders>> getAllOrders() {
        List<Orders> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    // CREATE order
    @PostMapping("/create")
    public ResponseEntity<String> createOrder(@RequestBody Orders orders) {
        CustomerResponse customerResponse = customerClientService.getCustomer(orders.getCustomerId());

        if(customerResponse.getErrMsg()!= null && customerResponse.getErrMsg().contains("Customer Not found")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(customerResponse.getErrMsg());

        } else if(customerResponse.getErrMsg()!= null && customerResponse.getErrMsg().contains("Customer Service Temporarily Unavailable")) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("Customer Service Temporarily Unavailable");

        }
        Orders savedOrder = orderService.createOrders(orders);
        return new ResponseEntity<>("Order Placed for customer : " + savedOrder.getCustomerId(), HttpStatus.CREATED);
    }
}