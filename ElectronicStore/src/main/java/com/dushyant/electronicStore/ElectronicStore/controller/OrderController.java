package com.dushyant.electronicStore.ElectronicStore.controller;

import com.dushyant.electronicStore.ElectronicStore.dtos.*;
import com.dushyant.electronicStore.ElectronicStore.services.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.xml.transform.OutputKeys;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;



    //create
    @PostMapping
    public ResponseEntity<OrderDto> createOrder(@Valid @RequestBody CreateOrderRequest request){

        OrderDto order = orderService.createOrder(request);
        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }

    //remove order
    @PreAuthorize("hasRole('ADMIN')") //Method Level Authrozation for admin
    @DeleteMapping("/{orderId}")
    public ResponseEntity<ApiResponseMessage> removeOrder(@PathVariable String orderId){
        orderService.removeOrder(orderId);
        ApiResponseMessage responseMessage = ApiResponseMessage.builder()
                .status(HttpStatus.OK)
                .message("order is removed !!")
                .success(true)
                .build();
        return new ResponseEntity<>(responseMessage, HttpStatus.OK);

    }

    //get Order of the user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderDto>> getOrderOfUser(@PathVariable String userId){
        List<OrderDto> ordersOfUser = orderService.getOrdersOfUser(userId);
        return new ResponseEntity<>(ordersOfUser, HttpStatus.OK);
    }


    //get Order of the user
    @GetMapping
    public ResponseEntity<PageableResponse<OrderDto>> getOrders(
               @RequestParam(value = "pageNumber", defaultValue = "0", required = false) int pageNumber,
               @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
               @RequestParam(value = "sortBy", defaultValue = "orderedDate", required = false) String sortBy,
               @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir
    ){

        PageableResponse<OrderDto> orders = orderService.getOrders(pageNumber,pageSize, sortBy, sortDir);
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }


    @PutMapping("/{orderId}")
    public ResponseEntity<OrderDto> updateOrder(@PathVariable("orderId") String orderId){

        OrderDto orderDto = orderService.updateOrder(orderId);
        return new ResponseEntity<>(orderDto, HttpStatus.OK);
    }



}
