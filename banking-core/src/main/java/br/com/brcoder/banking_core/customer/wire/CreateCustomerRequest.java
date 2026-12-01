package br.com.brcoder.banking_core.customer.wire;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Dados para iniciar o cadastro bancário")
public record CreateCustomerRequest(
  @Schema(
    description = "Nome completo do cliente",
    example = "Matina Souza",
    minLength = 3,
    maxLength = 150
  )
  @NotBlank 
  @Size(min = 3, max = 150)
  String fullName
) {}
