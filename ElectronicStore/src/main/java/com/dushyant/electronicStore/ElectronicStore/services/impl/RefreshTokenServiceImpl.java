package com.dushyant.electronicStore.ElectronicStore.services.impl;

import com.dushyant.electronicStore.ElectronicStore.dtos.RefreshTokenDto;
import com.dushyant.electronicStore.ElectronicStore.dtos.UserDto;
import com.dushyant.electronicStore.ElectronicStore.entities.RefreshToken;
import com.dushyant.electronicStore.ElectronicStore.entities.User;
import com.dushyant.electronicStore.ElectronicStore.exceptions.ResourceNotFoundException;
import com.dushyant.electronicStore.ElectronicStore.repositories.RefreshTokenRepository;
import com.dushyant.electronicStore.ElectronicStore.repositories.UserRepository;
import com.dushyant.electronicStore.ElectronicStore.services.RefreshTokenService;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {


    private UserRepository userRepository;

    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private ModelMapper modelMapper;

    public RefreshTokenServiceImpl(UserRepository userRepository, RefreshTokenRepository refreshTokenRepository) {
        this.userRepository = userRepository;
        this.refreshTokenRepository = refreshTokenRepository;
    }



    @Override
    public RefreshTokenDto createRefreshToken(String email) {
        // Find user by email or throw an exception if not found
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

        RefreshToken refreshToken = refreshTokenRepository.findByUser(user).orElse(null);

        if(refreshToken == null){
            // Create a new refresh tokenṣ
            refreshToken = RefreshToken.builder()
                    .user(user)
                    .token(UUID.randomUUID().toString())
                    .expiryDate(Instant.now().plusSeconds(5* 24 * 60 * 60)) // 50 days expiry
                    .build();
        }else{
            refreshToken.setToken(UUID.randomUUID().toString());
            refreshToken.setExpiryDate(Instant.now().plusSeconds(5* 24 * 60 * 60));
        }

        // Save and map to DTO
        RefreshToken savedToken = refreshTokenRepository.save(refreshToken);
        return modelMapper.map(savedToken, RefreshTokenDto.class);
    }


    @Override
    public RefreshTokenDto findByToken(String token) {

        RefreshToken refreshToken = refreshTokenRepository.findByToken(token).orElseThrow(() -> new ResourceNotFoundException("Token not found !!"));
        return modelMapper.map(refreshToken, RefreshTokenDto.class);
    }

    @Override
    public RefreshTokenDto verifyRefreshToken(RefreshTokenDto tokenDto) {

        var refreshToken = modelMapper.map(tokenDto, RefreshToken.class);

        if (tokenDto.getExpiryDate().compareTo(Instant.now()) < 0) {
            refreshTokenRepository.delete(refreshToken);
            throw new RuntimeException("Refresh Token Expired !!");

        }
        return tokenDto;
    }

    @Override
    public UserDto getUser(RefreshTokenDto dto) {

        RefreshToken refreshToken = refreshTokenRepository.findByToken(dto.getToken()).orElseThrow(() -> new ResourceNotFoundException("Token not found !!"));
        User user = refreshToken.getUser();
        return modelMapper.map(user, UserDto.class);
    }
}
