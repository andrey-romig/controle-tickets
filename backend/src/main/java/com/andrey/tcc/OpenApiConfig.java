package com.andrey.tcc;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(info = @Info(title = "TCC API", version = "1.0", description = "API para TCC"))
@Configuration
public class OpenApiConfig {}
