package com.dushyant.electronicStore.ElectronicStore.dtos;

import com.dushyant.electronicStore.ElectronicStore.entities.OrderItem;
import com.dushyant.electronicStore.ElectronicStore.entities.User;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class OrderDto {

    private String orderId;
    private String orderStatus = "Pending";
    private String paymentStatus = "Notpaid";
    private int orderAmount;
    private String billingAddress;
    private String billingPhone;
    private String billingName;
    private Date orderedDate = new Date();
    private Date deliveredDate;

//    private UserDto user;
    private List<OrderItemDto> orderItems = new ArrayList<>();




}
