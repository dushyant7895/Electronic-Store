package com.dushyant.electronicStore.ElectronicStore.repositories;

import com.dushyant.electronicStore.ElectronicStore.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {




}
