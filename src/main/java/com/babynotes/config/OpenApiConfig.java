package com.babynotes.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("BabyNotes API")
                        .description("API REST para gerenciamento de registros de bebês: refeições, higiene, medicamentos e peso.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Antonio Carlos Soares Prudencio")
                                .email("antoniocsprudencio@gmail.com")));
    }
}
