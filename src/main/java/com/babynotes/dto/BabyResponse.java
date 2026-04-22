package com.babynotes.dto;

import com.babynotes.domain.model.Baby;
import java.util.UUID;

public record BabyResponse(UUID id, String name) {

    public static BabyResponse from(Baby baby) {
        return new BabyResponse(baby.getId(), baby.getName());
    }
}
