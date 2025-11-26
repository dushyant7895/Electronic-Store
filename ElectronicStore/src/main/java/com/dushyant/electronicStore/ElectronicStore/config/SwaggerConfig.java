package com.dushyant.electronicStore.ElectronicStore.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI electronicStoreOpenAPI() {

        final String securitySchemeName = "Bearer Authentication";

        return new OpenAPI()
                .info(new Info()
                        .title("Electronic Store Backend Project API")
                        .version("1.0")
                        .description("This project is developed by Dushyant Kumar")
                        .contact(new Contact()
                                .name("Dushyant Kumar")
                                .email("dushyantkumar787898@gmail.com")
                        )
                )
                // Add Security Requirement
                .addSecurityItem(new SecurityRequirement()
                        .addList(securitySchemeName))
                // Add Security Scheme (JWT)
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name(securitySchemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                        )
                );
    }
}
