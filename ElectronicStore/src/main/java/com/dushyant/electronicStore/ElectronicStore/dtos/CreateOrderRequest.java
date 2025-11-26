package com.dushyant.electronicStore.ElectronicStore.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class CreateOrderRequest {

    @NotBlank(message = "Cart id is required !!")
    private String cartId;
    @NotBlank(message = "user id is required !!")
    private String userId;

    private String orderStatus = "Pending";
    private String paymentStatus = "Notpaid";
    private int orderAmount;
    @NotBlank(message = "Address is required !!")
    private String billingAddress;
    @NotBlank(message = "Phone no. is required !!")
    private String billingPhone;
    @NotBlank(message = "Billing name is required !!")
    private String billingName;


}
