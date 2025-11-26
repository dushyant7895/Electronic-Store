package com.dushyant.electronicStore.ElectronicStore.repositories;

import com.dushyant.electronicStore.ElectronicStore.entities.Category;
import com.dushyant.electronicStore.ElectronicStore.entities.Product;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, String> {

    //search
    Page<Product> findByTitleContaining(String subTitle, Pageable pageable);

    //find live product
    Page<Product> findByLiveTrue(Pageable pageable);

    //find product of the given category
    Page<Product> findByCategory(Category category, Pageable pageable);

}
