package com.dushyant.electronicStore.ElectronicStore.services.impl;

import com.dushyant.electronicStore.ElectronicStore.dtos.CreateOrderRequest;
import com.dushyant.electronicStore.ElectronicStore.dtos.OrderDto;
import com.dushyant.electronicStore.ElectronicStore.dtos.PageableResponse;
import com.dushyant.electronicStore.ElectronicStore.entities.*;
import com.dushyant.electronicStore.ElectronicStore.exceptions.BadApiRequestException;
import com.dushyant.electronicStore.ElectronicStore.exceptions.ResourceNotFoundException;
import com.dushyant.electronicStore.ElectronicStore.helper.Helper;
import com.dushyant.electronicStore.ElectronicStore.repositories.CartRepository;
import com.dushyant.electronicStore.ElectronicStore.repositories.OrderRepository;
import com.dushyant.electronicStore.ElectronicStore.repositories.UserRepository;
import com.dushyant.electronicStore.ElectronicStore.services.OrderService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collector;
import java.util.stream.Collectors;


@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private CartRepository cartRepository;

    @Override
    public OrderDto createOrder(CreateOrderRequest orderDto) {
        String userId = orderDto.getUserId();
        String cartId = orderDto.getCartId();
        //fetch User
        User user = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User not found in this given Id!!"));

        //fetch card
        Cart cart = cartRepository.findById(cartId).orElseThrow(()-> new ResourceNotFoundException("Cart with given id not found on server!!"));

        List<CartItem> cartItems = cart.getItems();

        if(cartItems.size() <= 0){
            throw new BadApiRequestException("Invalid number of items in cart!!");
        }


        Order order = Order.builder()
                .billingName(orderDto.getBillingName())
                .billingPhone(orderDto.getBillingPhone())
                .billingAddress(orderDto.getBillingAddress())
                .orderedDate(new Date())
                .deliveredDate(null)
                .paymentStatus(orderDto.getPaymentStatus())
                .orderStatus(orderDto.getOrderStatus())
                .orderId(UUID.randomUUID().toString())
                .user(user)
                .build();

        AtomicReference<Integer> orderAmount = new AtomicReference<>(0);
        List<OrderItem> orderItems = cartItems.stream().map(cartItem -> {

            //cartItem -> OrderItem
            OrderItem orderItem = OrderItem.builder()
                    .quantity(cartItem.getQuantity())
                    .product(cartItem.getProduct())
                    .totalPrice(cartItem.getQuantity()*cartItem.getProduct().getDiscountedPrice())
                    .order(order)
                    .build();
            orderAmount.set(orderAmount.get() + orderItem.getTotalPrice());

            return orderItem;
        }).collect(Collectors.toList());

        order.setOrderItems(orderItems);
        order.setOrderAmount(orderAmount.get());

        //clear the card
        cart.getItems().clear();

        cartRepository.save(cart);
        Order saveOrder = orderRepository.save(order);

        return modelMapper.map(saveOrder, OrderDto.class);
    }

    @Override
    public void removeOrder(String orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(()-> new ResourceNotFoundException("Order not found in this given id!! "));
        orderRepository.delete(order);
    }

    @Override
    public List<OrderDto> getOrdersOfUser(String userId) {
        User user = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("user not found in this given id"));
        List<Order> orders = orderRepository.findByUser(user);
        List<OrderDto> orderDtos = orders.stream().map(order -> modelMapper.map(order, OrderDto.class)).collect((Collectors.toList()));
        return orderDtos;
    }

    @Override
    public PageableResponse<OrderDto> getOrders(int pageNumber, int pageSize, String sortBy, String sortDir) {

        Sort sort = (sortDir.equalsIgnoreCase("desc")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending()) ;
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
        Page<Order> page = orderRepository.findAll(pageable);
        return Helper.getPageableResponse(page, OrderDto.class);

    }

    @Override
    public OrderDto updateOrder(String orderId) {

        //fetch Order
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found !!"));
        order.setPaymentStatus("Paid");
        Order saveOrder = orderRepository.save(order);

        return modelMapper.map(saveOrder, OrderDto.class);
    }
}
