package com.rummy.app.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public GroupedOpenApi rummyApi() {
        return GroupedOpenApi.builder()
                .group("rummy-api")
                .packagesToScan("com.rummy.app.controller")
                .build();
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Rummy Game API")
                        .version("1.0.0")
                        .description("Real-time Rummy Game Backend API")
                        .contact(new Contact().name("Rummy Dev Team").email("support@rummy.com"))
                        .license(new License().name("Apache 2.0").url("http://springdoc.org"))
                );
    }
}
