package com.babynotes.dto;

import com.babynotes.domain.enums.MealType;
import com.babynotes.domain.model.Meal;
import java.time.LocalDateTime;
import java.util.UUID;

public record MealResponse(UUID id, UUID babyId, LocalDateTime dateTime, MealType type, Double volume) {

    public static MealResponse from(Meal meal) {
        return new MealResponse(
                meal.getId(),
                meal.getBaby().getId(),
                meal.getDateTime(),
                meal.getType(),
                meal.getVolume()
        );
    }
}
