package com.dushyant.electronicStore.ElectronicStore.dtos;

import com.dushyant.electronicStore.ElectronicStore.entities.RefreshToken;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class JwtResponse {

    private String jwtToken;
    private UserDto user;
    private RefreshTokenDto refreshToken;

}
