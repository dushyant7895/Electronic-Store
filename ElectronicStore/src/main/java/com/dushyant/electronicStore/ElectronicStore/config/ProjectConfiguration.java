package com.dushyant.electronicStore.ElectronicStore.config;

import com.dushyant.electronicStore.ElectronicStore.services.CartService;
import com.dushyant.electronicStore.ElectronicStore.services.CategoryService;
import com.dushyant.electronicStore.ElectronicStore.services.FileService;
import com.dushyant.electronicStore.ElectronicStore.services.UserService;
import com.dushyant.electronicStore.ElectronicStore.services.impl.CartServiceImpl;
import com.dushyant.electronicStore.ElectronicStore.services.impl.CategoryServiceImpl;
import com.dushyant.electronicStore.ElectronicStore.services.impl.FileServiceImpl;
import com.dushyant.electronicStore.ElectronicStore.services.impl.UserServiceImpl;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfiguration {

    @Bean
    public ModelMapper mapper(){
        return new ModelMapper();
    }

    @Bean
    public UserService userService() {
        return new UserServiceImpl();
    }

    @Bean
    public FileService fileService() {
        return new FileServiceImpl();
    }

    @Bean
    public CategoryService categoryService() {
        return new CategoryServiceImpl();
    }

    @Bean
    public CartService cartService(){
        return new CartServiceImpl();
    }

}
