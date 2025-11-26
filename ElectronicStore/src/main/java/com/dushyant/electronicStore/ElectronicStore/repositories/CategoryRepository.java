package com.dushyant.electronicStore.ElectronicStore.repositories;

import com.dushyant.electronicStore.ElectronicStore.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, String> {

}
