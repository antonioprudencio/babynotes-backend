package com.babynotes.dto;

import com.babynotes.domain.enums.DoseUnit;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;

public record MedicationRequest(
        @NotNull UUID babyId,
        @NotNull LocalDateTime dateTime,
        @NotBlank String name,
        @NotNull Double dose,
        @NotNull DoseUnit unit
) {}
