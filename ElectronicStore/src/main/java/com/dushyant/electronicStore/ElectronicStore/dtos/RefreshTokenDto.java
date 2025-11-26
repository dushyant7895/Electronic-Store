package com.dushyant.electronicStore.ElectronicStore.dtos;

import lombok.*;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class RefreshTokenDto {

    private int id;
    private String token;
    private Instant expiryDate;
    private UserDto user;

}
