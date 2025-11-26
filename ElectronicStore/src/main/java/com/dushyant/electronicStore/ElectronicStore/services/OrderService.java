package com.dushyant.electronicStore.ElectronicStore.services;

import com.dushyant.electronicStore.ElectronicStore.dtos.CreateOrderRequest;
import com.dushyant.electronicStore.ElectronicStore.dtos.OrderDto;
import com.dushyant.electronicStore.ElectronicStore.dtos.PageableResponse;
import com.dushyant.electronicStore.ElectronicStore.dtos.ProductDto;

import java.util.List;

public interface OrderService {

    //create Order
    OrderDto createOrder(CreateOrderRequest orderDto);

    //remove order
    void removeOrder(String orderId);

    //get Orders of user
    List<OrderDto> getOrdersOfUser(String userId);

    //get orders
    PageableResponse<OrderDto> getOrders(int pageNumber, int pageSize, String sortBy, String sortDir);


    //update Category of product
    OrderDto updateOrder(String orderId);

    //order method(logic) related to order




}
