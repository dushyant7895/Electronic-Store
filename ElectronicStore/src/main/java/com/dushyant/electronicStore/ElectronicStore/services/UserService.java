package com.dushyant.electronicStore.ElectronicStore.services;

import com.dushyant.electronicStore.ElectronicStore.dtos.PageableResponse;
import com.dushyant.electronicStore.ElectronicStore.dtos.UserDto;
import com.dushyant.electronicStore.ElectronicStore.entities.User;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface UserService {

    //create

    UserDto createUser(UserDto userDto);

    //Update
    UserDto updateUser(UserDto userDto, String userId);

    //delete
    void deleteUser(String userId) throws IOException;

    //get all user
//    List<UserDto> getAllUser(int pageNumber, int pageSize, String sortBy, String sortDir);
    PageableResponse<UserDto> getAllUser(int pageNumber, int pageSize, String sortBy, String sortDir);


    //get Single by is
    UserDto getUserById(String userId);

    //get single user by email
    UserDto getUserByEmail(String email);

    //search user
    List<UserDto> searchUser(String keyword);

    //other user specific features

    Optional<User> findUserByEmailOptional(String email);


}
