package com.babynotes.dto;

import jakarta.validation.constraints.NotBlank;

public record BabyRequest(
        @NotBlank String name
) {}
