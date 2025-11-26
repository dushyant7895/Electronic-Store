package com.dushyant.electronicStore.ElectronicStore.services;

import com.dushyant.electronicStore.ElectronicStore.dtos.AddItemTocartRequest;
import com.dushyant.electronicStore.ElectronicStore.dtos.CartDto;

public interface CartService {

    //add items to cart

    //Case:1- cart for user is not available  : we will create the cart
    //Case:2- cart available add the items to cart
    CartDto addItemToCart(String userId, AddItemTocartRequest request);

    //remove item from cart
    void removeItemFromCart(String userId, int cartItem);

    //remove all item from cart
    void clearCart(String userId);

    CartDto getCartByUser(String userId);

}
