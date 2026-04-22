package com.babynotes.dto;

import com.babynotes.domain.model.WeightRecord;
import java.time.LocalDate;
import java.util.UUID;

public record WeightRecordResponse(UUID id, UUID babyId, LocalDate date, Double weightKg) {

    public static WeightRecordResponse from(WeightRecord record) {
        return new WeightRecordResponse(
                record.getId(),
                record.getBaby().getId(),
                record.getDate(),
                record.getWeightKg()
        );
    }
}
