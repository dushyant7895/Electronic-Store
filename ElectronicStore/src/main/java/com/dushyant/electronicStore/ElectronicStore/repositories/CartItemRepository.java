package com.dushyant.electronicStore.ElectronicStore.repositories;

import com.dushyant.electronicStore.ElectronicStore.entities.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Integer> {

}
