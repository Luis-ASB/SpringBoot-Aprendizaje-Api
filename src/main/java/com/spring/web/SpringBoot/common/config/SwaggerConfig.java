package com.spring.web.SpringBoot.common.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;


@OpenAPIDefinition(
        info = @Info(
                title = "User API",
                description = "description app",
                version = "1.00",
                contact = @Contact(
                        name = "Alberto", email = "user@gmail.com", url = "aaa"
                ),
                license = @License(
                        name = "name", url = "aaaa"
                ),
                termsOfService = "url"
        ),
        servers = @Server(
                url = "url",
                description = "production"
        )
)

@Configuration
public class SwaggerConfig {

}
