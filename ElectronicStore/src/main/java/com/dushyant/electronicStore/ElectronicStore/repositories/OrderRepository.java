package com.dushyant.electronicStore.ElectronicStore.repositories;

import com.dushyant.electronicStore.ElectronicStore.entities.Order;
import com.dushyant.electronicStore.ElectronicStore.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, String> {

    List<Order> findByUser(User user);

    
    
}
