package com.dushyant.electronicStore.ElectronicStore.services.impl;

import com.dushyant.electronicStore.ElectronicStore.dtos.AddItemTocartRequest;
import com.dushyant.electronicStore.ElectronicStore.dtos.CartDto;
import com.dushyant.electronicStore.ElectronicStore.entities.Cart;
import com.dushyant.electronicStore.ElectronicStore.entities.CartItem;
import com.dushyant.electronicStore.ElectronicStore.entities.Product;
import com.dushyant.electronicStore.ElectronicStore.entities.User;
import com.dushyant.electronicStore.ElectronicStore.exceptions.BadApiRequestException;
import com.dushyant.electronicStore.ElectronicStore.exceptions.ResourceNotFoundException;
import com.dushyant.electronicStore.ElectronicStore.repositories.CartItemRepository;
import com.dushyant.electronicStore.ElectronicStore.repositories.CartRepository;
import com.dushyant.electronicStore.ElectronicStore.repositories.ProductRepository;
import com.dushyant.electronicStore.ElectronicStore.repositories.UserRepository;
import com.dushyant.electronicStore.ElectronicStore.services.CartService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

public class CartServiceImpl implements CartService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Override
    public CartDto addItemToCart(String userId, AddItemTocartRequest request) {
        int quantity = request.getQuantity();

        if(quantity <= 0){
            throw  new BadApiRequestException("Requested quantity not valid");
        }

        String productId = request.getProductId();

        //fetch the product
        Product product = productRepository.findById(productId).orElseThrow(()-> new ResourceNotFoundException("Product not found in database !!"));

        //fetch the user from DB
        User user = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User not found in given id!!"));

        Cart cart = null;
        try {
            cart = cartRepository.findByUser(user).get();

        } catch (NoSuchElementException e) {
            cart = new Cart();
            cart.setCartId(UUID.randomUUID().toString());
            cart.setCreatedAt(new Date());
        }

        //perform cart operation
        //if cart items already present
        AtomicBoolean updated = new AtomicBoolean(false);
        List<CartItem> items = cart.getItems();
        items = items.stream().map(item->{
            if(item.getProduct().getProductId().equals(productId)){
                //item already present in cart just increase the quantity and total price
                item.setQuantity(quantity);
                item.setTotalPrice(quantity*product.getDiscountedPrice());
                updated.set(true);
            }
            return item;
        }).collect(Collectors.toList());

//         cart.setItems(updatedItem);

        //create items
        if(!updated.get()){
            CartItem cartItem = CartItem.builder()
                    .quantity(quantity)
                    .totalPrice(quantity * product.getDiscountedPrice())
                    .cart(cart)
                    .product(product)
                    .build();
            cart.getItems().add(cartItem);
        }



        cart.setUser(user);
        Cart updatedCart = cartRepository.save(cart);
        return mapper.map(updatedCart, CartDto.class);
    }

    @Override
    public void removeItemFromCart(String userId, int cartItem) {
        //condition

        CartItem cartItem1 = cartItemRepository.findById(cartItem).orElseThrow(()-> new ResourceNotFoundException("Cart Item not found!!"));
        cartItemRepository.delete(cartItem1);

    }

    @Override
    public void clearCart(String userId) {
        //Fetch the user from DB
        User user = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User not found in this Id!!"));

        Cart cart = cartRepository.findByUser(user).orElseThrow(()-> new ResourceNotFoundException("Cart of given user not found !!"));
        cart.getItems().clear();
        cartRepository.save(cart);
    }

    @Override
    public CartDto getCartByUser(String userId) {
        User user = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User not found in this Id!!"));
        Cart cart = cartRepository.findByUser(user).orElseThrow(()-> new ResourceNotFoundException("Cart of given user not found !!"));

        return mapper.map(cart, CartDto.class);

    }
}
