package br.com.brcoder.banking_core.onboarding.model;

import java.time.Instant;
import java.util.UUID;

public record OnboardingApplication(
  UUID id,
  String fullName,
  String email,
  ApplicationStatus applicationStatus,
  IdentityProvisioningStatus identityProvisioningStatus,
  String identitySubject,
  Instant createdAt,
  long version
) {}
