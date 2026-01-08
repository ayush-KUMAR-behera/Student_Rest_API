package com.ayush.configuration;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI studentApi(){
        return new OpenAPI()
                .info(new Info()
                        .title("Student Management API")
                        .description("Spring Boot REST API for Student CRUD Operations")
                        .version("1.0"));
    }
}
