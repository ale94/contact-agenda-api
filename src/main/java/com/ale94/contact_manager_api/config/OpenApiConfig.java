package com.ale94.contact_manager_api.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Contact Agenda API",
                version = "1.0",
                description = "Documentation for endpoints in Contact Agenda"
        )
)
public class OpenApiConfig {

}
