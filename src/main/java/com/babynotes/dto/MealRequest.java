package com.babynotes.dto;

import com.babynotes.domain.enums.MealType;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;

public record MealRequest(
        @NotNull UUID babyId,
        @NotNull LocalDateTime dateTime,
        @NotNull MealType type,
        Double volume
) {}
