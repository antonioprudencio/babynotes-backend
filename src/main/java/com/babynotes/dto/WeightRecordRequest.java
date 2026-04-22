package com.babynotes.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record WeightRecordRequest(
        @NotNull UUID babyId,
        @NotNull LocalDate date,
        @NotNull Double weightKg
) {}
