package br.com.brcoder.banking_core.customer.adapters.http;

import java.net.URI;

import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import br.com.brcoder.banking_core.customer.model.Customer;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.brcoder.banking_core.customer.contoller.CustomerUseCases;
import br.com.brcoder.banking_core.customer.wire.CreateCustomerRequest;
import br.com.brcoder.banking_core.customer.wire.CustomerResponse;
import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Clientes", description = "Cadastro bancário vinculado à identidade autenticada.")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/customers")
public class CustomerController {
  private final CustomerUseCases useCases;

  public CustomerController(CustomerUseCases useCases) {
    this.useCases = useCases;
  }

  @Operation(summary = "Cadastrar o cliente autenticado", description = """
        Criar um cliente em PENDING_VERIFICATION.

        A identidade é obtida do access token.
        O consumidor não escolhe o titular nem o status inicial
      """)
  @ApiResponses({
      @ApiResponse(responseCode = "201", description = "Cliente cadastrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CustomerResponse.class))),
      @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos", content = @Content),
      @ApiResponse(responseCode = "401", description = "Access token ausente, inválido ou expirado", content = @Content),
      @ApiResponse(responseCode = "409", description = "Identidade já vinculada a um cliente", content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
  })
  @PostMapping
  public ResponseEntity<CustomerResponse> register(
    @Parameter(hidden = true)
    @AuthenticationPrincipal Jwt jwt,
    @Valid @RequestBody CreateCustomerRequest request) {
    Customer customer = useCases.register(jwt.getSubject(), request.fullName());

    return ResponseEntity.created(URI.create("/customers/me")).body(CustomerResponse.from(customer));
  }

  @Operation(summary = "Consultar o próprio cadastro", description = "Identificar o cliente pelo subject do access token.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Cadastro encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CustomerResponse.class))),
    @ApiResponse(responseCode = "401", description = "Access token ausente, inválido ou expirado.", content = @Content),
    @ApiResponse(responseCode = "404", description = "Identidade autenticada sem cadastro bancário.", content = @Content( mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
  })
  @GetMapping("/me")
  public CustomerResponse me(@AuthenticationPrincipal Jwt jwt) {
    return CustomerResponse.from(useCases.findCurrentCustomer(jwt.getSubject()));
  }
}
