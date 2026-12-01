package br.com.brcoder.banking_core.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class OpenApiConfig {
  @Bean
  OpenAPI bankingOpenApi() {
    return new OpenAPI()
        .info(new Info()
            .title("Banking Core API")
            .version("v1")
            .description("""
                API educacional de core bancário.

                Autenticação por access token JWT emitido
                pelo Keycloak. Cadastro de identidade e
                cadastro bancário são etapas distintas.
                """))
        .components(new Components()
            .addSecuritySchemes(
                "bearerAuth",
                new SecurityScheme()
                    .type(SecurityScheme.Type.HTTP)
                    .scheme("bearer")
                    .description("""
                        Informe somente o access token, sem prefixo Bearer.""")));
  }
}
