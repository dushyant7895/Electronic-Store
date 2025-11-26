package com.dushyant.electronicStore.ElectronicStore.dtos;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class AddItemTocartRequest {

    private String productId;
    private int quantity;


}
