package com.lipao.trabalhobackend.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()

                .info(new Info()

                        .title("Raízes Nordeste API")

                        .version("1.0.0")

                        .description("""
                                API REST desenvolvida para gerenciamento de pedidos multicanais,
                                permitindo autenticação via JWT, criação de pedidos,
                                controle de estoque e processamento de pagamento simulado.
                                Projeto: desenvolvimento Back-End.
                                """)

                        .contact(new Contact()
                                .name("Luiz Felipe Avelar Oliveira")
                        )

                        .license(new License()
                                .name("Projeto Acadêmico")
                        )

                )

                .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"))

                .components(new Components()

                        .addSecuritySchemes(
                                "Bearer Authentication",

                                new SecurityScheme()

                                        .type(SecurityScheme.Type.HTTP)

                                        .scheme("bearer")

                                        .bearerFormat("JWT")
                        ));

    }
}