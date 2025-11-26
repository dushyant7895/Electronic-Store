package com.dushyant.electronicStore.ElectronicStore.dtos;

import com.dushyant.electronicStore.ElectronicStore.validate.User_vld;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryDto {

    private String categoryId;

    @NotBlank
    @Size(min=4, message = "title minimum 4 character required")
    private String title;

    @NotBlank(message = "description is required")
    private String description;

    @NotBlank(message = "Cover image is required")
    @User_vld(message = "image is Invalid")
    private String coverImage;
}
