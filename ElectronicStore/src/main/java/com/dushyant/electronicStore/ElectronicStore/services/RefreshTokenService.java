package com.dushyant.electronicStore.ElectronicStore.services;

import com.dushyant.electronicStore.ElectronicStore.dtos.RefreshTokenDto;
import com.dushyant.electronicStore.ElectronicStore.dtos.UserDto;
import com.dushyant.electronicStore.ElectronicStore.entities.RefreshToken;

public interface RefreshTokenService {

    //create
    RefreshTokenDto createRefreshToken(String userName);

    //find by token
    RefreshTokenDto findByToken(String token);

    //verify
    RefreshTokenDto verifyRefreshToken(RefreshTokenDto refreshToken);

    //get user
    UserDto getUser(RefreshTokenDto dto);



}
