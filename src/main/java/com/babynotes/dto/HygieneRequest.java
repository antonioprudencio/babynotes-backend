package com.babynotes.dto;

import com.babynotes.domain.enums.HygieneType;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;

public record HygieneRequest(
        @NotNull UUID babyId,
        @NotNull LocalDateTime dateTime,
        @NotNull HygieneType type,
        String observation
) {}
