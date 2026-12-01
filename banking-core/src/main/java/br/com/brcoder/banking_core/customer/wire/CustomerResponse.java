package br.com.brcoder.banking_core.customer.wire;

import java.time.Instant;
import java.util.UUID;

import br.com.brcoder.banking_core.customer.model.Customer;
import io.swagger.v3.oas.annotations.media.Schema;

public record CustomerResponse(
  @Schema(description = "Identificador do cliente bancário", example = "71197f48-3f71-46fd-bad9-ea77e2dcce1e")
  UUID id,
  @Schema(example = "Marina Souza")
  String fullName,
  @Schema(description = "Situação cadastral", example = "PENDING_VERIFICATION", allowableValues = {"PENDING_VERIFICATION", "ACTIVE", "BLOCKED"})
  String status,
  @Schema(description = "Instante de criação do cadastro", example = "2026-11-24T14:00:00Z")
  Instant createdAt
) {
  public static CustomerResponse from(Customer customer) {
    return new CustomerResponse(
      customer.id(), 
      customer.fullName(),
      customer.status().name(),
      customer.createdAt()
    );
  }
}
