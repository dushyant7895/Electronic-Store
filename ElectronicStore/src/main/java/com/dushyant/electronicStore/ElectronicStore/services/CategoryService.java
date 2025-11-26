package com.dushyant.electronicStore.ElectronicStore.services;

import com.dushyant.electronicStore.ElectronicStore.dtos.CategoryDto;
import com.dushyant.electronicStore.ElectronicStore.dtos.PageableResponse;

public interface CategoryService {

    //create
    CategoryDto create(CategoryDto categoryDto);

    //update
    CategoryDto update(CategoryDto categoryDto, String categoryId);

    //delete
    void delete(String categoryId);

    //get all
    PageableResponse<CategoryDto> getAll(int pageNumber, int pageSize, String sortBy, String sortDir);

    //get single category
    CategoryDto get(String categoryId);

    //search

}
