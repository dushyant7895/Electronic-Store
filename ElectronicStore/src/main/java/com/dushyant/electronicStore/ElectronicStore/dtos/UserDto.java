package com.dushyant.electronicStore.ElectronicStore.dtos;

import com.dushyant.electronicStore.ElectronicStore.entities.Role;
import com.dushyant.electronicStore.ElectronicStore.validate.User_vld;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    //It is used for transfering the data to the service Layer
    //It is like a model used for setter and getter function


    private String userId;

    @Size(min=3, max=15, message = "invalid Name!!")
    private String name;

//    @Email(message = "Invalid email")
    @Pattern(regexp = "^[a-z0-9][-a-z0-9._]+@([-a-z0-9]+\\.)+[a-z]{2,5}$", message = "Invalid email")
    @NotBlank(message = "email is required")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @Size(min=4, max=6, message = "Invalid gender!!")
    private String gender;

    private String about;

    @User_vld(message = "image is Invalid")
    private String imageName;

    private Set<RoleDto> roles = new HashSet<>();


}
