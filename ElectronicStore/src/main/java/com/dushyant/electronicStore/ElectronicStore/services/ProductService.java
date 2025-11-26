package com.dushyant.electronicStore.ElectronicStore.services;

import com.dushyant.electronicStore.ElectronicStore.dtos.PageableResponse;
import com.dushyant.electronicStore.ElectronicStore.dtos.ProductDto;
import com.dushyant.electronicStore.ElectronicStore.dtos.UserDto;

import java.util.List;

public interface ProductService {
    //create
    ProductDto create(ProductDto productDto);

    //update
    ProductDto update(ProductDto productDto, String productId);

    //delete
    void delete(String productId);

    //get Single
    ProductDto get(String productId);

    //get All
//    List<ProductDto> getAll(int pageNumber, int pageSize, String sortBy, String sortDir);
    PageableResponse<ProductDto> getAll(int pageNumber, int pageSize, String sortBy, String sortDir);


    //get All : Live
//    List<ProductDto> getAllLive();
    PageableResponse<ProductDto> getAllLive(int pageNumber, int pageSize, String sortBy, String sortDir);


    //search Product
//    List<ProductDto> searchByTitle(String subTitle);
    PageableResponse<ProductDto> searchByTitle(String subTitle, int pageNumber, int pageSize, String sortBy, String sortDir);

    //create product with category
    ProductDto createWithCategory(ProductDto productDto, String categoryId);

    //update Category of product
    ProductDto updateCategory(String productId, String categoryId);

    //get All Product of the category
    PageableResponse<ProductDto> getAllOfCategory(String categoryId, int pageNumber, int pageSize, String sortBy, String sortDir);

}
