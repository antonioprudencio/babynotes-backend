package com.babynotes.dto;

import com.babynotes.domain.enums.DoseUnit;
import com.babynotes.domain.model.Medication;
import java.time.LocalDateTime;
import java.util.UUID;

public record MedicationResponse(UUID id, UUID babyId, LocalDateTime dateTime, String name, Double dose, DoseUnit unit) {

    public static MedicationResponse from(Medication medication) {
        return new MedicationResponse(
                medication.getId(),
                medication.getBaby().getId(),
                medication.getDateTime(),
                medication.getName(),
                medication.getDose(),
                medication.getUnit()
        );
    }
}
