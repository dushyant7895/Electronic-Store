package com.dushyant.electronicStore.ElectronicStore.dtos;

import com.dushyant.electronicStore.ElectronicStore.entities.Order;
import com.dushyant.electronicStore.ElectronicStore.entities.Product;
import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class OrderItemDto {

    private int orderItemId;
    private int quantity;
    private int totalPrice;
    private ProductDto product;
//    private OrderDto order;



}
