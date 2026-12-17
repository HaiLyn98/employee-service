package com.company.employeeservice.infraestructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.aspectj.apache.bcel.classfile.Module;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;


@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI employeeOpenApi(){
        return new OpenAPI()
                .info(new Info()
                        .title("Employee Service API")
                        .version("1.0.0")
                        .description("API REST with Hexagonal architecture for employee management"));
    }

    @Bean
    public Clock systemClock(){
        return Clock.systemDefaultZone();
    }

}